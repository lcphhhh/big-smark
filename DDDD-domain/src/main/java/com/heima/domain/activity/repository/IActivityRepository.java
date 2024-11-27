package com.heima.domain.activity.repository;


import com.heima.domain.activity.model.aggregate.CreateOrderAggregate;
import com.heima.domain.activity.model.entity.ActivityCountEntity;
import com.heima.domain.activity.model.entity.ActivityEntity;
import com.heima.domain.activity.model.entity.ActivitySkuEntity;

import java.util.Date;

/**
 * @author Fuzhengwei bugstack.cn @小傅哥
 * @description 活动仓储接口
 * @create 2024-03-16 10:31
 */
public interface IActivityRepository {

    ActivitySkuEntity queryActivitySku(Long sku);

    ActivityEntity queryRaffleActivityByActivityId(Long activityId);

    ActivityCountEntity queryRaffleActivityCountByActivityCountId(Long activityCountId);

    void doSaveOrder(CreateOrderAggregate createOrderAggregate);

    /**
     * 缓存sku库存
     * @param sku
     * @param skuCountSurplus
     */
    void cacheSkuCount(Long sku, Integer skuCountSurplus);

    /**
     * 扣减sku缓存
     * @param sku
     */
    Boolean stockSkuCount(Long sku, Date endDateTime);

    /**
     * 清空库存
     * @param sku
     * @return
     */
     Boolean clearSkuCount(Long sku);

    /**
     * 清空缓存队列
     * @param sku
     */
     void clearQueue(Long sku);

    /**
     * 发送延迟队列
     * @param sku
     */
    void sendDelayQueue(Long sku);

    /**
     * 获取队列中的数据
     * @return
     */
     Long takeQueueValue();

    /**
     * 更新数据库sku库存
     * @param sku
     */
    void updateSkuStock(Long sku);
}
