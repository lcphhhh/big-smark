package com.heima.domain.strategy.model.entity;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RaffleFatorEntry {
    /** 抽奖策略ID */
    private Long strategyId;
    /** 用户ID */
    private String userId;
    /** 用户积分 */
    private Long sore= 4500L;
    /** 奖品ID */
    private Integer awardId;



}
