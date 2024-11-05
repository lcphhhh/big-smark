package api;


import api.dto.AwardListRequestDTO;
import api.dto.AwardListResponseDTO;
import api.dto.RaffleRequestDTO;
import api.dto.RaffleResponseDTO;
import com.heima.types.model.Responce;

import java.util.List;

/**
 * 抽奖服务接口
 */
public interface IReffleService {
    /**
     * 奖品装配
     * @param strategyId
     * @return
     */
    public Responce<Boolean> StrategyArmory(Long strategyId);

    /**
     * 查询奖品列表
     * @param awardListRequestDTO
     * @return
     */
    public Responce<List<AwardListResponseDTO>> quertAwardList(AwardListRequestDTO awardListRequestDTO);

    /**
     * 抽奖接口
     * @param raffleRequestDTO
     * @return
     */
   public Responce<RaffleResponseDTO> Raffle(RaffleRequestDTO raffleRequestDTO);
}
