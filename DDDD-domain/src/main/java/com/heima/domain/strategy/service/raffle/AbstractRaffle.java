package com.heima.domain.strategy.service.raffle;

import com.heima.domain.strategy.model.entity.RaffleActionEntry;
import com.heima.domain.strategy.model.entity.RaffleAwardEntry;
import com.heima.domain.strategy.model.entity.RaffleFatorEntry;
import com.heima.domain.strategy.model.entity.StrategyEntry;
import com.heima.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import com.heima.domain.strategy.model.vo.RuleTreeVO;
import com.heima.domain.strategy.repository.IStrategyrepository;
import com.heima.domain.strategy.service.armory.IStrategyDispatch;
import com.heima.domain.strategy.service.rule.claim.ILogicClaim;
import com.heima.domain.strategy.service.rule.claim.factory.DefaultChainFactory;
import com.heima.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import com.heima.domain.strategy.service.rule.tree.factory.engine.DecisionTreeEngine;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.security.SecureRandom;
import java.util.List;
@Slf4j
@Service
public abstract class AbstractRaffle implements IRaffle{
    @Override
    public RaffleAwardEntry performRaffle(RaffleFatorEntry raffleFatorEntry) {
        String userId= raffleFatorEntry.getUserId();
        Long strategyId=raffleFatorEntry.getStrategyId();
        // 1.责任链抽奖计算【这步拿到的是初步的抽奖ID，之后需要根据ID处理抽奖】注意；黑名单、权重等非默认抽奖的直接返回抽奖结果
        DefaultChainFactory.StrategyAwardVO chainStrategyAwardVO = raffleLogicChain(userId, strategyId);
        log.info("抽奖策略计算-责任链 {} {} {} {}", userId, strategyId, chainStrategyAwardVO.getAwardId(), chainStrategyAwardVO.getLogicModel());
        // 2.如果是规则抽奖，则直接返回奖品
        if(!chainStrategyAwardVO.getLogicModel().equals(DefaultChainFactory.logicModels.RULE_DEFAULT.getCode())){return RaffleAwardEntry.builder()
                .awardId(chainStrategyAwardVO.getAwardId())
                .build();
        }
        // 3.如果是兜底抽奖，则要进行规则树的过滤
        DefaultTreeFactory.StrategyAwardVO treeStrategyAwardVO=raffleLogicTree(userId,strategyId,chainStrategyAwardVO.getAwardId()) ;
        log.info("抽奖策略计算-规则树 {} {} {} {}", userId, strategyId, treeStrategyAwardVO.getAwardId(), treeStrategyAwardVO.getAwardRuleValue());
        // 4. 返回抽奖结果
        return RaffleAwardEntry.builder()
                .awardId(treeStrategyAwardVO.getAwardId())
                .awardConfig(treeStrategyAwardVO.getAwardRuleValue())
                .build();

    }

    public abstract DefaultChainFactory.StrategyAwardVO raffleLogicChain(String userId,Long strategyId);
    public abstract DefaultTreeFactory.StrategyAwardVO raffleLogicTree(String userId,Long strategyId,Integer awardId);
}
