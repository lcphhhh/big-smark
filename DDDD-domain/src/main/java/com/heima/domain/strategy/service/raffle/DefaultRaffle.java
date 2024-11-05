package com.heima.domain.strategy.service.raffle;

import com.heima.domain.strategy.model.entity.RaffleActionEntry;
import com.heima.domain.strategy.model.entity.RaffleFatorEntry;
import com.heima.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import com.heima.domain.strategy.model.vo.RuleTreeVO;
import com.heima.domain.strategy.repository.IStrategyrepository;
import com.heima.domain.strategy.service.armory.IStrategyDispatch;
import com.heima.domain.strategy.service.rule.claim.ILogicClaim;
import com.heima.domain.strategy.service.rule.claim.factory.DefaultChainFactory;
import com.heima.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import com.heima.domain.strategy.service.rule.tree.factory.engine.DecisionTreeEngine;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

@Service
public class DefaultRaffle extends AbstractRaffle {
    @Resource
    private IStrategyrepository respository;
    @Resource
    private DefaultChainFactory chainFactory;
    @Resource
    private DefaultTreeFactory treeFactory;


    @Override
    public DefaultChainFactory.StrategyAwardVO raffleLogicChain(String userId, Long strategyId) {
        ILogicClaim LogicClaim = chainFactory.openLogicClaim( strategyId);
        DefaultChainFactory.StrategyAwardVO chainStrategyAwardVO = LogicClaim.logic(userId, strategyId);
        return chainStrategyAwardVO;
    }

    @Override
    public DefaultTreeFactory.StrategyAwardVO raffleLogicTree(String userId,Long strategyId,Integer awardId) {
        RuleTreeVO ruleTreeVO=respository.queryRuleTreeVO();
        DecisionTreeEngine TreeEngine = treeFactory.openLogicTree(ruleTreeVO);
        DefaultTreeFactory.StrategyAwardVO treeStrategyAwardVO=TreeEngine.process(userId,strategyId,awardId) ;
        return treeStrategyAwardVO;
    }
}
