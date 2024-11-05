package com.heima.infrastructure.persistent.dao;

import com.heima.infrastructure.persistent.po.Strategy;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StrategyDAO {
public List<Strategy> queryStrategyList(Long strategyId);
}
