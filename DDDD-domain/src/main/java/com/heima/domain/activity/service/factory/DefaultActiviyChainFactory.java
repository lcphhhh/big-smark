package com.heima.domain.activity.service.factory;

import com.heima.domain.activity.service.rule.IActionChain;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class DefaultActiviyChainFactory {

    private final IActionChain actionChain;

    public DefaultActiviyChainFactory(Map<String , IActionChain> actionChains) {

      actionChain= actionChains.get(ActionModel.activity_base_action);
      actionChain.appendNext(actionChains.get(ActionModel.activity_sku_stock_action));

    }

    public IActionChain openActionChain() {
        return this.actionChain;
    }


    @AllArgsConstructor
    public enum ActionModel {

        activity_base_action("activity_base_action", "活动的库存、时间校验"),
        activity_sku_stock_action("activity_sku_stock_action", "活动sku库存"),
        ;

        private final String code;
        private final String info;

    }
}
