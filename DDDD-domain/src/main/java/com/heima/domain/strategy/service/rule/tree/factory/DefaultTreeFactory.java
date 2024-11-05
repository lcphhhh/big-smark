package com.heima.domain.strategy.service.rule.tree.factory;

import com.heima.domain.strategy.model.vo.RuleTreeVO;
import com.heima.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import com.heima.domain.strategy.service.rule.tree.ILogicTree;
import com.heima.domain.strategy.service.rule.tree.factory.engine.DecisionTreeEngine;
import lombok.*;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class DefaultTreeFactory {
    private Map<String, ILogicTree> treeNodeGroup;
   public DefaultTreeFactory(Map<String,ILogicTree> treeNodeGroup) {
        this.treeNodeGroup=treeNodeGroup;
   }

    public DecisionTreeEngine openLogicTree(RuleTreeVO ruleTreeVO) {
        return new DecisionTreeEngine(treeNodeGroup,ruleTreeVO);
    }
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class TreeActionEntry{
        private RuleLogicCheckTypeVO ruleLogicCheckTypeVO;
        private StrategyAwardVO strategyAwardVO;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class StrategyAwardVO {
        /** 抽奖奖品ID - 内部流转使用 */
        private Integer awardId;
        /** 抽奖奖品规则 */
        private String awardRuleValue;
    }
    @Getter
    @AllArgsConstructor
    public enum logicModels{
        RULE_LOCK("rule_lock","【抽奖中规则】判断抽奖次数是否符合"),
        RULE_LUCKAWARD("rule_luck_award","【抽奖前规则】黑名单规则过滤，命中黑名单则直接返回");

        public String code;
        public String info;
    }
}
