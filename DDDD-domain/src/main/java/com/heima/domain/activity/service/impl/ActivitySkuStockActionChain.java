package com.heima.domain.activity.service.impl;

import com.heima.domain.activity.model.entity.ActivityCountEntity;
import com.heima.domain.activity.model.entity.ActivityEntity;
import com.heima.domain.activity.model.entity.ActivitySkuEntity;
import com.heima.domain.activity.repository.IActivityRepository;
import com.heima.domain.activity.service.rule.AbstractActionChain;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Slf4j
@Component("activity_sku_stock_action")
public class ActivitySkuStockActionChain extends AbstractActionChain {
    @Resource
    private IActivityRepository activityRepository;

    @Override
    public Boolean action(ActivitySkuEntity activitySkuEntity, ActivityEntity activityEntity, ActivityCountEntity activityCountEntity) {
        // 1. 扣减缓存
        Boolean status = activityRepository.stockSkuCount(activitySkuEntity.getSku(),activityEntity.getEndDateTime());
        // 2. 发送延迟队列扣减库存
        activityRepository.sendDelayQueue(activitySkuEntity.getSku());
        return status;
    }
}
