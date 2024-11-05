package com.heima.domain.strategy.service.armory;

import com.heima.domain.strategy.model.entity.RaffleAwardEntry;
import com.heima.domain.strategy.model.entity.StrategyAwardEntry;
import com.heima.domain.strategy.model.entity.StrategyEntry;
import com.heima.domain.strategy.model.entity.StrategyRuleEntry;
import com.heima.domain.strategy.repository.IStrategyrepository;

import com.heima.types.common.Constants;
import org.springframework.stereotype.Service;


import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.util.*;

/**
 * 抽奖策略装配
 */

@Service
public class StrategyArmory implements IStrategyArmory,IStrategyDispatch,IAwardList{
//    查询策略装配
    @Resource
    private IStrategyrepository iStrategyrepository;

    //对所有抽奖值进行填充，包括全部填充和分别根据不同的抽奖规则填充
    public void assembleLotorryStrategy(Long strategyId) {
        // 查询所有的策略配置
        List<StrategyAwardEntry> syrategyAwardEntryList=iStrategyrepository.queryStrategyAwardList(strategyId);
        //1 先配置没有规则权重的所有奖品的情况
        assembleLotorryStrategy(String.valueOf(strategyId),syrategyAwardEntryList);

        //2 针对奖品的数量进行缓存
        for(StrategyAwardEntry strategyAwardEntry:syrategyAwardEntryList){
            Integer awardId = strategyAwardEntry.getAwardId();
            Integer awardCount = strategyAwardEntry.getAwardCount();
            iStrategyrepository.cacheAwardCount(strategyId,awardId,awardCount);
        }

        //3.1  获取策略实体
        List<StrategyEntry> strategyEntryList= iStrategyrepository.queryStrategyList(strategyId);
        StrategyEntry strategyEntry=strategyEntryList.get(0);
        //3.2 判断策略实体的策略模式有没有rule_weight
        String ruleweight = strategyEntry.getruleweight();
        if(ruleweight==null)return;
        //获取rule_weight在策略规则中的值
        StrategyRuleEntry strategyRuleEntry=iStrategyrepository.queryStrategyRule(strategyId,ruleweight);
        //解析值得到一个map数组
        Map<String,List<Integer>> keyvalues= strategyRuleEntry.getRuleWeightValue();
        //根据所有的key配置所需的策略实体，并分别进行装配
        Set<String> keys = keyvalues.keySet();
        for (String key : keys) {
            //克隆一份总策略配置实体
            ArrayList<StrategyAwardEntry> syrategyAwardEntryListclone=new ArrayList<>(syrategyAwardEntryList);
            List<Integer> values = keyvalues.get(key);
            //移除所有不在列表里的awardid的实体对象
            syrategyAwardEntryListclone.removeIf(entry->!values.contains(entry.getAwardId()));
            assembleLotorryStrategy(String.valueOf(strategyId).concat("_").concat(key),syrategyAwardEntryListclone);
        }
    }

    //公共的装配方法,在这里面实现根据得到的实体列表进行概率填充
    public void assembleLotorryStrategy(String key,List<StrategyAwardEntry> syrategyAwardEntryList) {
            //2.获取最小概率值
            BigDecimal minAwardRate=syrategyAwardEntryList.stream()
                    // ClassName::methodName--用于方法引用，
                    //map用于将流中的每个元素转换为另一种形式表示对传入的方法。参数可以是Lambda 表达式，返回要转换的类型
                    //StrategyAwardEntry::getAwardRate是简化的表达式
                    .map(StrategyAwardEntry::getAwardRate)
                    //min返回最小的值，BigDecimal::compareTo是判断的函数，
                    .min(BigDecimal::compareTo)
                    .orElse(BigDecimal.ZERO);
            //3.获取概率值总和
            BigDecimal totalAwardRate=syrategyAwardEntryList.stream()
                    .map(StrategyAwardEntry::getAwardRate)
                    //reduce（初始值，合并函数） 可以将流中的所有元素组合成一个值
                    //合并函数用于定义如何将两个值结合在一起
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            //4.用1 % 0.0001获取概率范围
            //0 是 scale，它表示小数位数。在这个例子中，0 表示结果将舍入为整数，即没有小数位。
            //RoundingMode.CEILING 是舍入模式，它表示总是向上舍入。例如，如果计算结果是 2.3，它会舍入为 3。
            BigDecimal rateRange=totalAwardRate.divide(minAwardRate,0, RoundingMode.CEILING);

            //5 根据每件奖品的概率填充数组
            ArrayList<Integer> StrategyAwardSearchRatesTable =new ArrayList<>(rateRange.intValue());
            for (StrategyAwardEntry strategyAwardEntry : syrategyAwardEntryList) {
                Integer awardId = strategyAwardEntry.getAwardId();
                BigDecimal awardRate = strategyAwardEntry.getAwardRate();
                //intValue将BigDecimal 的值转换为 int 类型
                for (int i=0;i<rateRange.multiply(awardRate).setScale(0,RoundingMode.CEILING).intValue();i++) {
                    StrategyAwardSearchRatesTable.add(awardId);
                }
            }
            //6.乱序
            Collections.shuffle(StrategyAwardSearchRatesTable);
            //7.用map存储数值
//        HashMap<Integer,Integer> shuffledStrategyAwardSearchRatesTable=new HashMap<>();
//        for (Integer i=0;i<StrategyAwardSearchRatesTable.size();i++) {
//            shuffledStrategyAwardSearchRatesTable.put(i,StrategyAwardSearchRatesTable.get(i));
//        }
            // 8.存储到redis
            iStrategyrepository.storeStrategyAwardSearchRatesTable(key,rateRange.intValue(),StrategyAwardSearchRatesTable);
        }

    //key的值有两种，一种是不带权重的，则输入的key就是strategyId，一种是带权重的，则输入的key就是strategyId_4000
    @Override
    public Integer getRandomAwardId(String key) {
        Integer rateRange=iStrategyrepository.getRateRange(key);
        return iStrategyrepository.getRandomAwardId(key,new SecureRandom().nextInt(rateRange));
    }

    /**
     * 获取奖品列表
     * @param strategyId
     * @return
     */
    @Override
    public List<StrategyAwardEntry> queryRaffleAwardList(Long strategyId) {
        return iStrategyrepository.queryRaffleAwardList(strategyId);


    }
}

