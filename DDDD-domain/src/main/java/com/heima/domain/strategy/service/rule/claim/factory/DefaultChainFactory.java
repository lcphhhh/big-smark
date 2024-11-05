package com.heima.domain.strategy.service.rule.claim.factory;

import com.heima.domain.strategy.model.entity.StrategyEntry;
import com.heima.domain.strategy.repository.IStrategyrepository;
import com.heima.domain.strategy.service.rule.claim.ILogicClaim;
import lombok.*;
import org.springframework.stereotype.Service;

import java.util.IllformedLocaleException;
import java.util.List;
import java.util.Map;

@Service
public class DefaultChainFactory {
    private final Map<String, ILogicClaim> logicChainGroup;
    private final IStrategyrepository strategyRepository;
    public DefaultChainFactory(Map<String, ILogicClaim> logicChainGroup, IStrategyrepository strategyRepository) {
        this.logicChainGroup = logicChainGroup;
        this.strategyRepository = strategyRepository;
    }
    public ILogicClaim openLogicClaim(Long strategyId){
        List<StrategyEntry> strategyEntries = strategyRepository.queryStrategyList(strategyId);
        String[] ruleModels = strategyEntries.get(0).ruleModels();
        ILogicClaim LogicClaim = logicChainGroup.get(ruleModels[0]);
        ILogicClaim current=LogicClaim;
        for(int i=1;i<ruleModels.length;i++){
            current=current.appenNext(logicChainGroup.get(ruleModels[i]));
        }
        current.appenNext(logicChainGroup.get("default"));
        return LogicClaim;
    }
    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class StrategyAwardVO {
        /** 抽奖奖品ID - 内部流转使用 */
        private Integer awardId;
        /**  */
        private String logicModel;
    }
    @Getter
    @AllArgsConstructor
    public enum logicModels{
        RULE_WIGHT("rule_weight","【抽奖前规则】根据抽奖权重返回可抽奖范围KEY"),
        RULE_BACKLIST("rule_blacklist","【抽奖前规则】黑名单规则过滤，命中黑名单则直接返回"),
        RULE_DEFAULT("default","【抽奖前规则】兜底抽奖，直接返回奖品");
        public String code;
        public String info;
    }
}
