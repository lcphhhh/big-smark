package com.heima.types.common;

public class Constants {

    public final static String SPLIT = ",";
    public final static String UNDERLINE = "_";
    public static class RedisKey {
        public static String STRATEGY_AWARD_KEY = "big_market_strategy_award_key_";
        public static String STRATEGY_AWARD_LIST_KEY = "big_market_strategy_award_list_key_";
        public static String STRATEGY_KEY = "big_market_strategy_key_";
        public static String STRATEGY_RULE_KEY = "big_market_strategy_rule_key_";
        public static String STRATEGY_RATE_TABLE_KEY = "big_market_strategy_rate_table_key_";
        public static String STRATEGY_RATE_RANGE_KEY = "big_market_strategy_rate_range_key_";
        public static String STRATEGY_AWARD_COUNT_KEY = "strategy_award_count_key_";
        public static String STRATEGY_AWARD_COUNT_QUEUE_KEY = "strategy_award_count_queue_key";
        public static String ACTIVITY_KEY = "big_market_activity_key_";
        public static String ACTIVITY_SKU_KEY = "big_market_activity_sku_key_";
        public static String ACTIVITY_COUNT_KEY = "big_market_activity_count_key_";
        public static String ACTIVITY_SKU_COUNT_KEY = "activity_sku_count_key_";
        public static String ACTIVITY_SKU_COUNT_QUEUE_KEY = "activity_sku_count_queue_key";
    }

   public static class JWTKey{
       public static String USER_ID="userid";
   }
    public static class MessageConstant{
        public static final String ACCOUNT_NOT_FOUND = "账号不存在";
        public static final String PASSWORD_ERROR = "用户名或密码错误";
    }
}
