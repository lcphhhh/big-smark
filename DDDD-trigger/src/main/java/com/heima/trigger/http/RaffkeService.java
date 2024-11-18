package com.heima.trigger.http;

import api.IReffleService;
import api.dto.AwardListRequestDTO;
import api.dto.AwardListResponseDTO;
import api.dto.RaffleRequestDTO;
import api.dto.RaffleResponseDTO;
import com.alibaba.fastjson.JSON;
import com.heima.domain.strategy.model.entity.RaffleAwardEntry;
import com.heima.domain.strategy.model.entity.RaffleFatorEntry;
import com.heima.domain.strategy.model.entity.StrategyAwardEntry;
import com.heima.domain.strategy.service.armory.IAwardList;
import com.heima.domain.strategy.service.armory.IStrategyArmory;
import com.heima.domain.strategy.service.raffle.IRaffle;
import com.heima.types.enums.ResponseCode;
import com.heima.types.model.Responce;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
@Slf4j
@RestController
@CrossOrigin("${app.config.cross-origin}")
@RequestMapping("/api/${app.config.api-version}/raffle/")
public class RaffkeService implements IReffleService {
    @Resource
    private IStrategyArmory strategyArmory;
    @Resource
    private IAwardList awardList;
    @Resource
    private IRaffle raffle;
    @Override
    @GetMapping("strategy_armory")
    public Responce<Boolean> StrategyArmory(Long strategyId) {
        try {
            strategyArmory.assembleLotorryStrategy(strategyId);
            Responce<Boolean> responce=Responce.<Boolean>builder()
                    .code(ResponseCode.SUCCESS.getCode())
                    .info(ResponseCode.SUCCESS.getInfo())
                    .data(true)
                    .build();

            return responce;
        }catch (Exception e) {
            log.error("抽奖策略装配失败 strategyId：{}", strategyId, e);
            return Responce.<Boolean>builder()
                    .code(ResponseCode.UN_ERROR.getCode())
                    .info(ResponseCode.UN_ERROR.getInfo())
                    .data(false)
                    .build();

        }

    }

    @Override
    @PostMapping("quertAwardList")
    public Responce<List<AwardListResponseDTO>> quertAwardList(@RequestBody AwardListRequestDTO awardListRequestDTO) {
        try {
            List<StrategyAwardEntry> raffleAwardEntries = awardList.queryRaffleAwardList(awardListRequestDTO.getStrategyId());
            List<AwardListResponseDTO> awardListResponseDTOList=new ArrayList<>();
            for (StrategyAwardEntry raffleAwardEntry : raffleAwardEntries) {
                AwardListResponseDTO responseDTO=AwardListResponseDTO.builder()
                        .awardId(raffleAwardEntry.getAwardId())
                        .awardSubtitle(raffleAwardEntry.getAwardSubtitle())
                        .awardTitle(raffleAwardEntry.getAwardTitle())
                        .sort(raffleAwardEntry.getSort())
                        .build();
                awardListResponseDTOList.add(responseDTO);
            }
            return  Responce.<List<AwardListResponseDTO>>builder()
                    .code(ResponseCode.SUCCESS.getCode())
                    .info(ResponseCode.SUCCESS.getInfo())
                    .data(awardListResponseDTOList)
                    .build();
        }catch (Exception e) {
            log.error("查询奖品列表失败 strategyId：{}", awardListRequestDTO.getStrategyId(), e);
            return Responce.<List<AwardListResponseDTO>>builder()
                    .code(ResponseCode.UN_ERROR.getCode())
                    .info(ResponseCode.UN_ERROR.getInfo())
                    .build();
        }

    }

    @Override
    @PostMapping("raffle")
    public Responce<RaffleResponseDTO> Raffle(@RequestBody RaffleRequestDTO raffleRequestDTO) {
try {
    RaffleAwardEntry awardEntry = raffle.performRaffle(RaffleFatorEntry.builder()
            .userId("system")
            .strategyId(raffleRequestDTO.getStrategyId())
            .build());
    return Responce.<RaffleResponseDTO>builder()
            .code(ResponseCode.SUCCESS.getCode())
            .info(ResponseCode.SUCCESS.getInfo())
            .data(RaffleResponseDTO.builder().awardId(awardEntry.getAwardId()).build())
            .build();
}catch (Exception e) {
    log.error("执行抽奖失败 strategyId：{}", raffleRequestDTO.getStrategyId(), e);
    return Responce.<RaffleResponseDTO>builder()
            .code(ResponseCode.UN_ERROR.getCode())
            .info(ResponseCode.UN_ERROR.getInfo())
            .build();
}
    }

    @PostMapping("task")
    public Responce<RaffleResponseDTO>  test(@RequestBody String name){
        log.info("测试连接{}",name);
        return Responce.<RaffleResponseDTO>builder()
                .code(ResponseCode.SUCCESS.getCode())
                .info(ResponseCode.SUCCESS.getInfo())
                .build();
    }


}
