package com.heima.domain.strategy.model.entity;

import com.heima.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import lombok.*;

/**
 * 存放一些筛选后的结果，即进行装配前所需的物料
 * @param <T>
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RaffleActionEntry<T extends RaffleActionEntry.RaffleEntry> {
    public String code= RuleLogicCheckTypeVO.ALLOW.getCode();
    public String info= RuleLogicCheckTypeVO.ALLOW.getInfo();
    public String ruleModel;
    public T data;
    public static class RaffleEntry{

    }
    //不同的抽奖阶段用不同的数据
    @Builder
    @AllArgsConstructor
    @Getter
    @Data
    @NoArgsConstructor
    public static class RaffleBeforeEntry extends RaffleEntry{
        //如果是黑名单用户则直接返回对应的奖品id
        public Integer awardId;
        //如果不是则返回权重key值：4000、5000、6000
        public String key;


    }
    @Builder
    @AllArgsConstructor
    @Getter
    @Data
    @NoArgsConstructor
    public static class RaffleCenterEntry extends RaffleEntry{
        //当抽中需要次数解锁的奖品时，返回随机积分范围
        public Integer ScoreScope;
    }
    @Builder
    @Getter
    @Data
    @NoArgsConstructor
    public static class RaffleAfterEntry extends RaffleEntry{

    }
}
