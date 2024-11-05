package com.heima.domain.strategy.service.rule.claim.impl;

import com.heima.domain.strategy.model.entity.RaffleActionEntry;
import com.heima.domain.strategy.model.entity.StrategyRuleEntry;
import com.heima.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import com.heima.domain.strategy.repository.IStrategyrepository;
import com.heima.domain.strategy.service.armory.IStrategyDispatch;
import com.heima.domain.strategy.service.rule.claim.AbstractLogicClaim;
import com.heima.domain.strategy.service.rule.claim.factory.DefaultChainFactory;


import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Set;


@Component("rule_weight")
public class RuleWeightClaim extends AbstractLogicClaim {
    @Resource
    private IStrategyrepository repository;
    @Resource
    private IStrategyDispatch strategyDispatch;
    // 根据用户ID查询用户抽奖消耗的积分值，本章节我们先写死为固定的值。后续需要从数据库中查询。
    public Long userScore = 0L;

    @Override
    public DefaultChainFactory.StrategyAwardVO logic(String userId, Long strategyId) {
        StrategyRuleEntry strategyRuleEntry = repository.queryStrategyRule(strategyId, DefaultChainFactory.logicModels.RULE_WIGHT.getCode());
        Map<String, List<Integer>> ruleValue = strategyRuleEntry.getRuleWeightValue();
        String key = null;
        Set<String> values = ruleValue.keySet();    //4000 5000 6000
        for (String value : values) {
            Long v = (long) Integer.parseInt(value);
            if (v <= userScore) key = value;
        }
        if (key != null) {
            Integer AwardId = strategyDispatch.getRandomAwardId(String.valueOf(strategyId).concat("_").concat(key));
            return DefaultChainFactory.StrategyAwardVO.builder()
                    .awardId(AwardId)
                    .logicModel(DefaultChainFactory.logicModels.RULE_WIGHT.getCode())
                    .build();
        }
        return next().logic(userId, strategyId);
    }
}

