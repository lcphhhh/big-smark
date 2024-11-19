package com.heima.domain.strategy.model.entity;

import com.heima.domain.strategy.service.rule.claim.factory.DefaultChainFactory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StrategyRuleEntry {
    /** 抽奖策略ID */
    private Long strategyId;
    /** 抽奖奖品ID【规则类型为策略，则不需要奖品ID】 */
    private Integer awardId;
    /** 抽象规则类型；1-策略规则、2-奖品规则 */
    private Integer ruleType;
    /** 抽奖规则类型【rule_random - 随机值计算、rule_lock - 抽奖几次后解锁、rule_luck_award - 幸运奖(兜底奖品)】 */
    private String ruleModel;
    /** 抽奖规则比值 */
    private String ruleValue;
    /** 抽奖规则描述 */
    private String ruleDesc;

    public Map<String, List<Integer>> getRuleWeightValue(){
        //4000:102,103,104,105 5000:102,103,104,105,106,107 6000,102,103,104,105,106,107,108,109
        if(!ruleModel.equals(DefaultChainFactory.logicModels.RULE_WIGHT.getCode()))return null;
        Map<String, List<Integer>> ruleValue1 = new HashMap<>();
        String[] grouds=ruleValue.split(" ");
        for(String groud:grouds){
            String[] parts = groud.split(":");
            if(parts.length!=2){
                throw new IllegalArgumentException("rule_weight rule_rule invalid input format" + groud);
            }
            String[] values = parts[1].split(",");
            List<Integer> valueList = new ArrayList<>();
            for(String value:values){
                valueList.add(Integer.parseInt(value));
            }
            ruleValue1.put(parts[0],valueList);
        }
        return ruleValue1;
    }
    public List<String> getRuleBackListValue(){
        if(!ruleModel.equals(DefaultChainFactory.logicModels.RULE_BACKLIST.getCode()))return null;
        List<String> RuleBackList = new ArrayList<>();
        String awardId=ruleValue.split(":")[0];
        String[] split = ruleValue.split(":")[1].split(",");

        for(String ruleBack:split){
            RuleBackList.add(ruleBack);
        }

        return RuleBackList;
    }


    public Integer getRuleLuckAwardValue() {
       String[] values= ruleValue.split(",");
       return Integer.parseInt(values[1]);
    }
}
