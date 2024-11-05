package com.heima.domain.strategy.service.rule.tree;

import com.heima.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;

public interface ILogicTree {
    public DefaultTreeFactory.TreeActionEntry logic(String userId, Long strategyId, Integer awardId);
}
