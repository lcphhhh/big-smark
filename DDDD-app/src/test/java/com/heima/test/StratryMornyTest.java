package com.heima.test;

import com.heima.domain.strategy.service.armory.IStrategyArmory;
import com.heima.domain.strategy.service.armory.IStrategyDispatch;
import com.heima.infrastructure.persistent.redis.IRedisService;
import lombok.extern.slf4j.Slf4j;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class StratryMornyTest {
 @Autowired
 private IStrategyArmory strategyArmory;

 private IStrategyDispatch iStrategyDispatch;

    @Before
    public void Armorytest() {
        strategyArmory.assembleLotorryStrategy(100001L);
    }
    @Test //测试不带权重的
    public void getRomdontest() {
        for (int i = 0; i < 10000; i++) {
            log.info("测试结果---{}",iStrategyDispatch.getRandomAwardId("100001"));
        }
    }

    @Test //测试带权重的
    public void getRomdontest1() {
        for (int i = 0; i < 10000; i++) {
            log.info("测试结果---{}",iStrategyDispatch.getRandomAwardId("100001_40000"));
        }
    }




}
