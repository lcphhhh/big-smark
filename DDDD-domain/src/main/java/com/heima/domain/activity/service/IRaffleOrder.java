package com.heima.domain.activity.service;


import com.heima.domain.activity.model.entity.ActivityOrderEntity;
import com.heima.domain.activity.model.entity.ActivityShopCartEntity;
import com.heima.domain.activity.model.entity.SkuRechargeEntity;

/**
 * @author Fuzhengwei bugstack.cn @小傅哥
 * @description 抽奖活动订单接口
 * @create 2024-03-16 08:38
 */
public interface IRaffleOrder {


    /**
     * 创建sku充值订单
     * @param skuRechargeEntity
     * @return
     */
    String createSkuRechargeOrder(SkuRechargeEntity skuRechargeEntity);
}
