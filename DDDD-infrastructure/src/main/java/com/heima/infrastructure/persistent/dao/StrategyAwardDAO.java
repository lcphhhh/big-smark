package com.heima.infrastructure.persistent.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.heima.infrastructure.persistent.po.Award;
import com.heima.infrastructure.persistent.po.StrategyAward;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StrategyAwardDAO extends BaseMapper<StrategyAward> {

    List<StrategyAward> queryStrategyList(Long strategyId);
}
