package com.heima.test;

import com.heima.domain.strategy.model.entity.RaffleAwardEntry;
import com.heima.domain.strategy.model.entity.RaffleFatorEntry;
import com.heima.domain.strategy.service.armory.IStrategyArmory;
import com.heima.domain.strategy.service.raffle.DefaultRaffle;
import com.heima.infrastructure.persistent.po.Award;
import lombok.extern.slf4j.Slf4j;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class ReffleTask {
    @Resource
    DefaultRaffle raffle;
    @Autowired
    private IStrategyArmory strategyArmory;
    //只装配一次
//    @Before
//    public void Armorytest() {
//        strategyArmory.assembleLotorryStrategy(100001L);
//    }
    @Test
    public void task(){
        RaffleFatorEntry fatorEntry2=RaffleFatorEntry.builder().sore(6000L).strategyId(100001L).userId("user007").build();
        for(int i=0;i<1000;i++){
            RaffleAwardEntry raffleAwardEntry2 = raffle.performRaffle(fatorEntry2);
            log.info("奖品id为{}",raffleAwardEntry2.getAwardId());
        }
    }
}
