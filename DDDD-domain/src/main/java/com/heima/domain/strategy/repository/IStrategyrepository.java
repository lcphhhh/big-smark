package com.heima.domain.strategy.repository;

import com.heima.domain.strategy.model.entity.*;
import com.heima.domain.strategy.model.vo.RuleTreeVO;
import com.heima.domain.strategy.model.vo.StrategyAwardStockKeyVO;

import java.util.ArrayList;
import java.util.List;

public interface IStrategyrepository {

  public List<StrategyAwardEntry> queryStrategyAwardList(Long strategyId);

  void storeStrategyAwardSearchRatesTable(String key, Integer rateRange, ArrayList<Integer> shuffledStrategyAwardSearchRatesTable);

  Integer getRateRange(String strategyId);

  Integer getRandomAwardId(String strategyId, int key);

  List<StrategyEntry> queryStrategyList(Long strategyId);

  StrategyRuleEntry queryStrategyRule(Long strategyId, String ruleweight);


  List<StrategyRuleEntry> queryRuleModel(Long strategyId, Integer awardId);


  StrategyRuleEntry queryRuleValue(Long strategyId, String logicModels);

    RuleTreeVO queryRuleTreeVO();
  /**
   * 缓存奖品库存
   * @param awardCount 库存值
   */
  void cacheAwardCount(Long strategyId, Integer awardId, Integer awardCount);

  /**
   * 扣减缓存里的库存
   * @param strategyId
   * @param awardId
   * @return
   */
  Boolean subtractionAwardStock(Long strategyId, Integer awardId);

  /**
   * 将扣减缓存的信息发送到队列
   * @param strategyId
   * @param awardId
   */
  void StockConsumeSendQueue(Long strategyId, Integer awardId);

  /**
   * 获取队列中的数据
   * @return
   */
  StrategyAwardStockKeyVO takeQueueValue();

  /**
   * 更新数据库中的库存信息
   * @param strategyId
   * @param awardId
   */
  void updateAwardStock(Long strategyId, Integer awardId);

  /**
   * 获取奖品列表
   *
   * @param strategyId
   * @return
   */
    List<StrategyAwardEntry> queryRaffleAwardList(Long strategyId);
}
