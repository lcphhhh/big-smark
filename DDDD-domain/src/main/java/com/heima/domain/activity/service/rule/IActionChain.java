package com.heima.domain.activity.service.rule;

import com.heima.domain.activity.model.entity.ActivityCountEntity;
import com.heima.domain.activity.model.entity.ActivityEntity;
import com.heima.domain.activity.model.entity.ActivitySkuEntity;

public interface IActionChain  extends IActionChainArmory{
    Boolean action(ActivitySkuEntity activitySkuEntity, ActivityEntity activityEntity, ActivityCountEntity activityCountEntity);
}
