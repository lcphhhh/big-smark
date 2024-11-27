package com.heima.domain.activity.armory;

import com.heima.domain.activity.model.entity.ActivitySkuEntity;
import com.heima.domain.activity.repository.IActivityRepository;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
@Component
public class ActivityArmory implements IActivityArmory {

    @Resource
    private IActivityRepository activityRepository;

    /**
     * 获取sku库存并缓存起来
     * @param sku
     * @return
     */
    @Override
    public boolean assembleActivitySku(Long sku) {
        ActivitySkuEntity activitySkuEntity=activityRepository.queryActivitySku(sku);
        if(activitySkuEntity==null){return false;}
        Integer SkuCountSurplus = activitySkuEntity.getStockCountSurplus();
        //将sku库存缓存到redis中
        activityRepository.cacheSkuCount(sku,SkuCountSurplus);
        return true;
    }
}
