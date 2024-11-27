package com.heima.test;

import com.heima.domain.activity.armory.IActivityArmory;
import com.heima.domain.activity.model.entity.SkuRechargeEntity;
import com.heima.domain.activity.service.IRaffleOrder;
import lombok.extern.slf4j.Slf4j;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class ActivityTest {

    @Resource
    private IRaffleOrder orderService;
    @Resource
    private IActivityArmory armoryService;

    @Test
    public void before() {
        armoryService.assembleActivitySku(9011L);
    }

    @Test
    public void test() {

        for(int i=0;i<10;i++){
            String aa="bicusibv"+i;
            SkuRechargeEntity skuRechargeEntity =  SkuRechargeEntity.builder()
                    .userId("user0001")
                    .sku(9011L)
                    .outBusinessNo(aa)
                    .build();
            orderService.createSkuRechargeOrder(skuRechargeEntity);
        }

    }
}
