package com.heima.infrastructure.persistent.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.heima.infrastructure.persistent.po.RuleTreeNode;
import com.heima.infrastructure.persistent.po.RuleTreeNodeLine;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RuleTreeNodeDAO extends BaseMapper<RuleTreeNode> {
}
