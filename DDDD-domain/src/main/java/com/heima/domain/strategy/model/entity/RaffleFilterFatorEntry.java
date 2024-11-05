package com.heima.domain.strategy.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RaffleFilterFatorEntry {
    /** 抽奖策略ID */
    private Long strategyId;
    /** 用户ID */
    private Long userId;

}
