package com.heima.test;

import com.heima.domain.strategy.model.entity.StrategyRuleEntry;
import com.heima.domain.strategy.model.vo.RuleTreeVO;
import com.heima.domain.strategy.repository.IStrategyrepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Repository;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class MPTest {
    @Resource
    IStrategyrepository repository;
    @Test
    public void test() {
        RuleTreeVO ruleTreeVO = repository.queryRuleTreeVO();
        log.info(ruleTreeVO.getTreeNodeMap().toString());
    }
}
