package com.heima.domain.strategy.service.armory;

import com.heima.domain.strategy.model.entity.RaffleAwardEntry;
import com.heima.domain.strategy.model.entity.StrategyAwardEntry;

import java.util.List;

public interface IAwardList {
    public List<StrategyAwardEntry> queryRaffleAwardList(Long strategyId);
}
