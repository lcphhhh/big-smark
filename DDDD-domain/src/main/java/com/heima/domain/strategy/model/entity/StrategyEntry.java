package com.heima.domain.strategy.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StrategyEntry {
    /** 抽奖策略ID */
    private Long strategyId;
    /** 抽奖策略描述 */
    private String strategyDesc;
    /** 抽奖模式 */
    private String ruleModels;

    public String getruleweight(){
        String[] str = ruleModels.split(",");
        for(String s:str){
            if("rule_weight".equals(s)){
                return s;
            }
        }
        return null;
    }
    public String[] ruleModels(){
        return ruleModels.split(",");
    }
}
