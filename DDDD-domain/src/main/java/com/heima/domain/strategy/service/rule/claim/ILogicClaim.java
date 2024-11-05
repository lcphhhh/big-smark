package com.heima.domain.strategy.service.rule.claim;

import com.heima.domain.strategy.service.rule.claim.factory.DefaultChainFactory;

public interface  ILogicClaim {
     ILogicClaim next();
     ILogicClaim appenNext(ILogicClaim next);
     public abstract DefaultChainFactory.StrategyAwardVO logic(String userId, Long strategyId);


}
