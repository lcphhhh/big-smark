package com.heima.domain.strategy.service.rule.tree.impl;

import com.heima.domain.strategy.model.entity.StrategyRuleEntry;
import com.heima.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import com.heima.domain.strategy.repository.IStrategyrepository;

import com.heima.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import com.heima.domain.strategy.service.rule.tree.ILogicTree;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 *次数校验结点
 */
@Slf4j
@Component("rule_lock")
public class RuleLockTreeNode implements ILogicTree {
    @Resource
    private IStrategyrepository repository;
    @Override
    public DefaultTreeFactory.TreeActionEntry logic(String userId, Long strategyId, Integer awardId) {
        /** 用户抽奖次数 */
        Integer UserRaffletimes=0;
        DefaultTreeFactory.TreeActionEntry entry=null;
        //实验阶段
        //根据策略id、奖品id查询奖品有没有规则
        List<StrategyRuleEntry> ruleEntries= repository.queryRuleModel(strategyId,awardId);
        //判断有没有rule_lock规则实体
        StrategyRuleEntry ruleLockEntry = ruleEntries.stream().filter(r -> r.getRuleModel().equals(DefaultTreeFactory.logicModels.RULE_LOCK.getCode())).findFirst().orElse(null);
        //如果有，判断是否通过条件
        if (ruleLockEntry != null) {
            Integer ruleValue = Integer.valueOf(ruleLockEntry.getRuleValue());
            if(UserRaffletimes<ruleValue){
                //当抽奖次数达不到条件时，给兜底奖品
                log.info("用户抽奖次数达不到条件，给随机积分奖励");
                StrategyRuleEntry ruleLuckAwardEntry = ruleEntries.stream().filter(r -> r.getRuleModel().equals(DefaultTreeFactory.logicModels.RULE_LUCKAWARD.getCode())).findFirst().orElse(null);
                Integer ScoreScope= ruleLuckAwardEntry.getRuleLuckAwardValue();
                entry =DefaultTreeFactory.TreeActionEntry
                        .builder()
                        .ruleLogicCheckTypeVO(RuleLogicCheckTypeVO.TAKE_OVER)
                        .build();
            }
        }
        entry =DefaultTreeFactory.TreeActionEntry
                .builder()
                .ruleLogicCheckTypeVO(RuleLogicCheckTypeVO.ALLOW)
                .build();
        return entry;
    }
}
