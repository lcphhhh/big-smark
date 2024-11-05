package com.heima.domain.strategy.service.rule.claim.impl;

import com.heima.domain.strategy.model.entity.RaffleActionEntry;
import com.heima.domain.strategy.model.entity.StrategyRuleEntry;
import com.heima.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import com.heima.domain.strategy.repository.IStrategyrepository;
import com.heima.domain.strategy.service.armory.IStrategyDispatch;
import com.heima.domain.strategy.service.rule.claim.AbstractLogicClaim;
import com.heima.domain.strategy.service.rule.claim.factory.DefaultChainFactory;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
@Slf4j
@Component("rule_blacklist")
public class BackListClaim extends AbstractLogicClaim {
    @Resource
    private IStrategyDispatch strategyDispatch;
    @Resource
    private IStrategyrepository repository;
    @Override
    public DefaultChainFactory.StrategyAwardVO logic(String userId, Long strategyId) {
        Integer AwardId = strategyDispatch.getRandomAwardId(String.valueOf(strategyId));
        StrategyRuleEntry backlistRuleEntry = repository.queryRuleValue(strategyId, DefaultChainFactory.logicModels.RULE_BACKLIST.getCode());
        List<String> BackListid = backlistRuleEntry.getRuleBackListValue();
        String AwardID=backlistRuleEntry.getRuleValue().split(":")[0];
        for(String backListid:BackListid){
            if(BackListid.equals(userId)){
                log.info("抽奖责任链-黑名单接管 userId: {} strategyId: {} ruleModel: {} awardId: {}", userId, strategyId, DefaultChainFactory.logicModels.RULE_BACKLIST, AwardID);
                return DefaultChainFactory.StrategyAwardVO.builder()
                        .awardId(AwardId)
                        .logicModel(DefaultChainFactory.logicModels.RULE_BACKLIST.getCode())
                        .build();

            }
        }
        return next.logic(userId, strategyId);

    }
}
