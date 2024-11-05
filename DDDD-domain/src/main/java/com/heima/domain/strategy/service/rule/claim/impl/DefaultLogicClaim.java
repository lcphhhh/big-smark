package com.heima.domain.strategy.service.rule.claim.impl;

import com.heima.domain.strategy.model.entity.StrategyRuleEntry;
import com.heima.domain.strategy.repository.IStrategyrepository;
import com.heima.domain.strategy.service.armory.IStrategyDispatch;
import com.heima.domain.strategy.service.rule.claim.AbstractLogicClaim;
import com.heima.domain.strategy.service.rule.claim.factory.DefaultChainFactory;


import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;


@Component("default")
public class DefaultLogicClaim extends AbstractLogicClaim {
    @Resource
    private IStrategyDispatch strategyDispatch;
    @Override
    public DefaultChainFactory.StrategyAwardVO logic(String userId, Long strategyId) {
        Integer AwardId = strategyDispatch.getRandomAwardId(String.valueOf(strategyId));
          return DefaultChainFactory.StrategyAwardVO.builder()
                .awardId(AwardId)
                .logicModel(DefaultChainFactory.logicModels.RULE_DEFAULT.getCode())
                .build();

    }
}
