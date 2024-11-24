package com.heima.trigger.job;

import com.heima.domain.activity.repository.IActivityRepository;
import com.heima.domain.strategy.model.vo.StrategyAwardStockKeyVO;
import com.heima.domain.strategy.repository.IStrategyrepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Slf4j
@Component()
public class UpdateSkuStockJob {
    @Resource
    private IActivityRepository repository;
    @Scheduled(cron = "0/5 * * * * ?")
    public void updateAwardStock() {
        try{
            Long sku = repository.takeQueueValue();
            if (sku == null) return;
            log.info("定时任务，更新sku消耗库存 sku:{} ",sku);
            repository.updateSkuStock(sku);
        }
        catch (Exception e){
            log.error("定时任务，更新sku消耗库存失败", e);
        }

    }
}
