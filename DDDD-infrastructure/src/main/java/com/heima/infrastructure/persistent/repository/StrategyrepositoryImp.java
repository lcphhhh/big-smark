package com.heima.infrastructure.persistent.repository;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.heima.domain.strategy.model.entity.*;
import com.heima.domain.strategy.model.vo.*;
import com.heima.domain.strategy.repository.IStrategyrepository;
import com.heima.infrastructure.persistent.dao.*;
import com.heima.infrastructure.persistent.po.*;
import com.heima.infrastructure.persistent.redis.IRedisService;
import com.heima.types.common.Constants;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RBlockingQueue;
import org.redisson.api.RDelayedQueue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Slf4j
@Repository
public class StrategyrepositoryImp implements IStrategyrepository {
    @Autowired
    private StrategyAwardDAO strategyAwardDAO;
    @Autowired
    private StrategyDAO strategyDAO;
    @Autowired
    private StrategyRuleDAO strategyRuleDAO;
    @Autowired
    private RuleTreeNodeLineDAO ruleTreeNodeLineDAO;
    @Autowired
    private RuleTreeNodeDAO ruleTreeNodeDAO;
    @Autowired
    private RuleTreeDAO ruleTreeDAO;
    @Autowired
    private AwardDAO awardDAO;
    @Autowired
    private IRedisService redisService;
    @Override

    public List<StrategyAwardEntry> queryStrategyAwardList(Long strategyId) {
        String key = Constants.RedisKey.STRATEGY_AWARD_KEY + strategyId;
        List<StrategyAwardEntry> strategyAwardEntries= redisService.getValue(key);
        if(strategyAwardEntries == null ) {
           List<StrategyAward> strategyAwards= strategyAwardDAO.queryStrategyList(strategyId);
            strategyAwardEntries=new ArrayList<StrategyAwardEntry>(strategyAwards.size());
           for(StrategyAward strategyAward : strategyAwards) {
               StrategyAwardEntry strategyAwardEntry = new StrategyAwardEntry().builder()
                       .awardId(strategyAward.getAwardId())
                       .awardCountSurplus(strategyAward.getAwardCountSurplus())
                       .awardCount(strategyAward.getAwardCount())
                       .awardRate(strategyAward.getAwardRate())
                       .build();
               strategyAwardEntries.add(strategyAwardEntry);
           }
           redisService.setValue(key, strategyAwardEntries);

        }
        return strategyAwardEntries;
    }
    @Override
    public void storeStrategyAwardSearchRatesTable(String key, Integer rateRange, ArrayList<Integer> shuffledStrategyAwardSearchRatesTable) {
        // 1.存储抽奖策略范围值
        redisService.setValue(Constants.RedisKey.STRATEGY_RATE_RANGE_KEY+key, rateRange);
        //2.存储概率查找表
//        redisService.addMap(Constants.RedisKey.STRATEGY_RATE_TABLE_KEY, shuffledStrategyAwardSearchRatesTable);
        int batchSize = 10000;
        List<Integer> batch = new ArrayList<>();
        for (int i = 0; i < shuffledStrategyAwardSearchRatesTable.size(); i++) {
            batch.add(shuffledStrategyAwardSearchRatesTable.get(i));
            if (batch.size() == batchSize || i == shuffledStrategyAwardSearchRatesTable.size() - 1) {
                redisService.addList(Constants.RedisKey.STRATEGY_RATE_TABLE_KEY+key, batch);
                batch.clear();
            }
        }
//        redisService.addList(Constants.RedisKey.STRATEGY_RATE_TABLE_KEY,shuffledStrategyAwardSearchRatesTable);
    }

    @Override
    public Integer getRateRange(String key) {
        return redisService.getValue(Constants.RedisKey.STRATEGY_RATE_RANGE_KEY+key);
    }

    @Override
    public Integer getRandomAwardId(String key, int randomvalue) {
        return redisService.getFromList(Constants.RedisKey.STRATEGY_RATE_TABLE_KEY+key,randomvalue);
    }


    @Override
    public List<StrategyEntry> queryStrategyList(Long strategyId) {
        String key = Constants.RedisKey.STRATEGY_KEY+strategyId;
      List<StrategyEntry> strategyEntryList = redisService.getValue(key);
      if(strategyEntryList != null) {
          return strategyEntryList;
      }
       List<Strategy> strategyList = strategyDAO.queryStrategyList(strategyId);
      strategyEntryList=new ArrayList<StrategyEntry>(strategyList.size());
      for(Strategy strategy:strategyList){
          StrategyEntry strategyEntry=StrategyEntry
                  .builder()
                  .strategyId(strategy.getStrategyId())
                  .ruleModels(strategy.getRuleModels())
                  .strategyDesc(strategy.getStrategyDesc())
                  .build();
          strategyEntryList.add(strategyEntry);
      }
        return strategyEntryList;
    }

    @Override
    public StrategyRuleEntry queryStrategyRule(Long strategyId, String rulemodel) {
        String key=Constants.RedisKey.STRATEGY_RULE_KEY+rulemodel;
        StrategyRuleEntry strategyRuleEntry= redisService.getValue(key);
        if(strategyRuleEntry!=null)return strategyRuleEntry;
       StrategyRule strategyRule= strategyRuleDAO.querystrategyrule(strategyId,rulemodel);
       strategyRuleEntry=new StrategyRuleEntry().builder()
               .ruleModel(strategyRule.getRuleModel())
               .ruleType(strategyRule.getRuleType())
               .ruleValue(strategyRule.getRuleValue())
               .ruleDesc(strategyRule.getRuleDesc())
               .build();
       return strategyRuleEntry;
    }

    /**
     * 基于strategyId和awardId查询规则实体
     * @param strategyId
     * @param awardId
     * @return
     */
    @Override
    public List<StrategyRuleEntry> queryRuleModel(Long strategyId, Integer awardId) {
        List<StrategyRule> strategyRuleList= strategyRuleDAO.querystrategyruleByAwardId( strategyId,  awardId);
        List<StrategyRuleEntry> strategyRuleEntries=new ArrayList<StrategyRuleEntry>();
        for(StrategyRule strategyRule:strategyRuleList){
            StrategyRuleEntry strategyRuleEntry=StrategyRuleEntry.builder()
                    .ruleModel(strategyRule.getRuleModel())
                    .ruleValue(strategyRule.getRuleValue())
                    .build();
            strategyRuleEntries.add(strategyRuleEntry);
        }
        return strategyRuleEntries;
    }

    @Override
    public StrategyRuleEntry queryRuleValue(Long strategyId,String logicModels) {
        QueryWrapper<StrategyRule> wrapper=new QueryWrapper<StrategyRule>().eq("strategy_id",strategyId)
                .eq("rule_model",logicModels);
        StrategyRule strategyRule = strategyRuleDAO.selectOne(wrapper);

        return StrategyRuleEntry.builder()
                .ruleValue(strategyRule.getRuleValue())
                .ruleDesc(strategyRule.getRuleDesc())
                .ruleModel(strategyRule.getRuleModel())
                .build();
    }

    @Override
    public RuleTreeVO queryRuleTreeVO() {

        List<RuleTreeNodeLine> ruleTreeNodeLines = ruleTreeNodeLineDAO.selectList(null);
        List<RuleTreeNode> ruleTreeNodes = ruleTreeNodeDAO.selectList(null);
        RuleTree ruleTree = ruleTreeDAO.selectList(null).get(0);
        Map<String, RuleTreeNodeVO> ruleTreeNodeVOMap=new HashMap<>();
        for(RuleTreeNode ruleTreeNode:ruleTreeNodes){
            List<RuleTreeNodeLineVO> ruleTreeNodeLineVOList=new ArrayList<>();
            for(RuleTreeNodeLine ruleTreeNodeLine:ruleTreeNodeLines){
                if(ruleTreeNodeLine.getRuleNodeFrom().equals(ruleTreeNode.getRuleKey())){
                    RuleTreeNodeLineVO ruleTreeNodeLineVO=RuleTreeNodeLineVO.builder()
                            .ruleLimitType(RuleLimitTypeVO.valueOf(ruleTreeNodeLine.getRuleLimitType()))
                            .ruleNodeTo(ruleTreeNodeLine.getRuleNodeTo())
                            .ruleLimitValue(RuleLogicCheckTypeVO.valueOf(ruleTreeNodeLine.getRuleLimitValue()))
                            .build();
                    ruleTreeNodeLineVOList.add(ruleTreeNodeLineVO);
                }
            }
            RuleTreeNodeVO ruleTreeNodeVO=RuleTreeNodeVO.builder()
                    .ruleDesc(ruleTreeNode.getRuleDesc())
                    .ruleValue(ruleTreeNode.getRuleValue())
                    .ruleKey(ruleTreeNode.getRuleKey())
                    .treeId(ruleTreeNode.getTreeId())
                    .treeNodeLineVOList(ruleTreeNodeLineVOList)
                    .build();
            ruleTreeNodeVOMap.put(ruleTreeNode.getRuleKey(), ruleTreeNodeVO);
        }

        return RuleTreeVO.builder()
                .treeDesc(ruleTree.getTreeDesc())
                .treeName(ruleTree.getTreeName())
                .treeNodeMap(ruleTreeNodeVOMap)
                .treeRootRuleNode(ruleTree.getTreeRootRuleKey())
                .build();
    }

    /**
     * 缓存奖品库存
     * @param awardCount 库存值
     */
    @Override
    public void cacheAwardCount(Long strategyId, Integer awardId, Integer awardCount) {
        String cacheKey=Constants.RedisKey.STRATEGY_AWARD_COUNT_KEY+strategyId+"_"+awardId;
        if (redisService.isExists(cacheKey)) return;
        redisService.setAtomicLong(cacheKey, awardCount);
    }
    /**
     * 扣减缓存里的库存
     * @param strategyId
     * @param awardId
     * @return
     */
    @Override
    public Boolean subtractionAwardStock(Long strategyId, Integer awardId) {
        String cacheKey=Constants.RedisKey.STRATEGY_AWARD_COUNT_KEY+strategyId+"_"+awardId;
        //逐一递减缓存
        long surplus = redisService.decr(cacheKey);
        if (surplus < 0) {
            redisService.setValue(cacheKey,0);
            return false;
        };
        //给每一个缓存都加一把分布式锁，防止在分布式环境下其他实例对cacheKey进行重复修改
        //加了锁后面如果恢复缓存怎么实现
        String lockkey=cacheKey+"_"+surplus;
        Boolean lock = redisService.setNx(lockkey);
        if (!lock) {
            log.info("策略奖品库存加锁失败 {}", lockkey);
        }
        return lock;
    }

    /**
     * 将扣减缓存的信息发送到队列
     * @param strategyId
     * @param awardId
     */
    @Override
    public void StockConsumeSendQueue(Long strategyId, Integer awardId) {
        StrategyAwardStockKeyVO strategyAwardStockKeyVO=StrategyAwardStockKeyVO.builder().awardId(awardId).strategyId(strategyId).build();
        String cacheKey = Constants.RedisKey.STRATEGY_AWARD_COUNT_QUEUE_KEY;
        RBlockingQueue<StrategyAwardStockKeyVO> blockingQueue = redisService.getBlockingQueue(cacheKey);
        RDelayedQueue<StrategyAwardStockKeyVO> delayedQueue = redisService.getDelayedQueue(blockingQueue);
        delayedQueue.offer(strategyAwardStockKeyVO, 3, TimeUnit.SECONDS);
    }

    /**
     * 获取队列中的数据
     * @return
     */
    @Override
    public StrategyAwardStockKeyVO takeQueueValue() {
        String cacheKey = Constants.RedisKey.STRATEGY_AWARD_COUNT_QUEUE_KEY;
        RBlockingQueue<StrategyAwardStockKeyVO> destinationQueue = redisService.getBlockingQueue(cacheKey);
        return destinationQueue.poll();
    }

    /**
     * 更新数据库中的库存信息
     * @param strategyId
     * @param awardId
     */
    @Override
    public void updateAwardStock(Long strategyId, Integer awardId) {
        UpdateWrapper<StrategyAward> wrapper = new UpdateWrapper<StrategyAward>()
                .eq("strategy_id", strategyId)
                .eq("award_id", awardId)
                .setSql("award_count_surplus = award_count_surplus -1");
        strategyAwardDAO.update(null,wrapper);
    }
    /**
     * 获取奖品列表
     *
     * @param strategyId
     * @return
     */
    @Override
    public List<StrategyAwardEntry> queryRaffleAwardList(Long strategyId) {
        String cacheKey = Constants.RedisKey.STRATEGY_AWARD_LIST_KEY + strategyId;
        List<StrategyAwardEntry>  awardEntryList=redisService.getValue(cacheKey);
        if (awardEntryList==null) {
            awardEntryList=new ArrayList<StrategyAwardEntry>();
            QueryWrapper<StrategyAward> wrapper = new QueryWrapper<StrategyAward>()
                    .ge("strategy_id", strategyId);
            List<StrategyAward> awards = strategyAwardDAO.selectList(wrapper);
            for (StrategyAward award : awards) {
                StrategyAwardEntry strategyAwardEntry=StrategyAwardEntry.builder()
                        .strategyId(award.getStrategyId())
                        .awardId(award.getAwardId())
                        .awardSubtitle(award.getAwardSubtitle())
                        .awardTitle(award.getAwardTitle())
                        .sort(award.getSort())
                        .build();
                awardEntryList.add(strategyAwardEntry);
            }
            redisService.setValue(cacheKey, awardEntryList);
        }
        return awardEntryList;
    }
}
