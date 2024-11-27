package com.heima.trigger.listener;


import com.heima.domain.activity.repository.IActivityRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Slf4j
@Component
public class ActivitySkuStockZeroCustomer {

    @Resource
    private IActivityRepository repository;

    @RabbitListener(queues = "simple.queues")
    public void listenWorkQueue2(Long sku) throws InterruptedException {
            log.info("接收到队列消息{}",sku);
            //清空缓存队列
            repository.clearQueue(sku);
            //清空库存
            repository.clearSkuCount(sku);
    }
}
