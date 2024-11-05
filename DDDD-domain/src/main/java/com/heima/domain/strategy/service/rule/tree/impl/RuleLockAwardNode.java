package com.heima.domain.strategy.service.rule.tree.impl;

import com.heima.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import com.heima.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import com.heima.domain.strategy.service.rule.tree.ILogicTree;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 兜底奖励结点
 */
@Slf4j
@Component("rule_luck_award")
public class RuleLockAwardNode implements ILogicTree {
    @Override
    public DefaultTreeFactory.TreeActionEntry logic(String userId, Long strategyId, Integer awardId) {
        DefaultTreeFactory.TreeActionEntry entry=null;
        entry =DefaultTreeFactory.TreeActionEntry
                .builder()
                .ruleLogicCheckTypeVO(RuleLogicCheckTypeVO.TAKE_OVER)
                .strategyAwardVO(DefaultTreeFactory.StrategyAwardVO.builder()
                        .awardId(101)
                        .awardRuleValue("1,100")
                        .build())
                .build();
        return entry;
    }
}
