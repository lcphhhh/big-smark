package com.heima.infrastructure.persistent.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.heima.infrastructure.persistent.po.StrategyRule;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StrategyRuleDAO extends BaseMapper<StrategyRule> {

    StrategyRule querystrategyrule(Long strategyId, String ruleModel);

    List<StrategyRule> querystrategyruleByAwardId(Long strategyId, Integer awardId);
}
