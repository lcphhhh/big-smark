package com.heima.domain.strategy.service.rule.tree.impl;

import com.heima.domain.strategy.model.vo.RuleLogicCheckTypeVO;

import com.heima.domain.strategy.repository.IStrategyrepository;
import com.heima.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import com.heima.domain.strategy.service.rule.tree.ILogicTree;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 扣减库存结点
 */
@Slf4j
@Component("rule_stock")
public class RuleStockNode implements ILogicTree {
    @Resource
    IStrategyrepository repository;

    @Override
    public DefaultTreeFactory.TreeActionEntry logic(String userId, Long strategyId, Integer awardId) {
        DefaultTreeFactory.TreeActionEntry entry=null;
        //1 判断是否能成功扣减缓存
        Boolean subtractionAwardStock = repository.subtractionAwardStock(strategyId, awardId);
        if(subtractionAwardStock){
            log.info("规则过滤-库存扣减-成功 userId:{} strategyId:{} awardId:{}", userId, strategyId, awardId);
            //扣减缓存之后就要对数据库的数据进行删减，需要将扣减的消息发送到队列中，后续在trigger的job中定时监听队列实现数据库的同步
            repository.StockConsumeSendQueue(strategyId,awardId);

            entry =DefaultTreeFactory.TreeActionEntry
                    .builder()
                    .ruleLogicCheckTypeVO(RuleLogicCheckTypeVO.TAKE_OVER)
                    .strategyAwardVO(DefaultTreeFactory.StrategyAwardVO.builder().awardId(awardId).build())
                    .build();
        }
        else {
            // 如果库存不足，则直接返回放行
            log.warn("规则过滤-库存扣减-告警，库存不足。userId:{} strategyId:{} awardId:{}", userId, strategyId, awardId);
            entry =DefaultTreeFactory.TreeActionEntry
                    .builder()
                    .ruleLogicCheckTypeVO(RuleLogicCheckTypeVO.ALLOW)
                    .build();
        }
        return entry;
    }
}
