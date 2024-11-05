package com.heima.domain.strategy.service.raffle;

import com.heima.domain.strategy.model.entity.RaffleAwardEntry;
import com.heima.domain.strategy.model.entity.RaffleFatorEntry;

/**
 * 抽奖接口
 */
public interface IRaffle {
    RaffleAwardEntry performRaffle(RaffleFatorEntry raffleFatorEntry);
}
