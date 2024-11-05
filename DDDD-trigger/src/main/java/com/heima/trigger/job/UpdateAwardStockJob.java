package com.heima.trigger.job;

import com.heima.domain.strategy.model.vo.StrategyAwardStockKeyVO;
import com.heima.domain.strategy.repository.IStrategyrepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
@Slf4j
@Component()
public class UpdateAwardStockJob {
    @Resource
    private IStrategyrepository repository;
    @Scheduled(cron = "0/5 * * * * ?")
    public void updateAwardStock() {
        try{
            StrategyAwardStockKeyVO strategyAwardStockKeyVO = repository.takeQueueValue();
            if (strategyAwardStockKeyVO == null) return;
            log.info("定时任务，更新奖品消耗库存 strategyId:{} awardId:{}", strategyAwardStockKeyVO.getStrategyId(), strategyAwardStockKeyVO.getAwardId());
            repository.updateAwardStock(strategyAwardStockKeyVO.getStrategyId(),strategyAwardStockKeyVO.getAwardId());
        }
        catch (Exception e){
            log.error("定时任务，更新奖品消耗库存失败", e);
        }

    }
}
