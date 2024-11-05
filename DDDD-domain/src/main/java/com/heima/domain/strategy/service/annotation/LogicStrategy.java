package com.heima.domain.strategy.service.annotation;



import com.heima.domain.strategy.service.rule.claim.factory.DefaultChainFactory;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface LogicStrategy {
DefaultChainFactory.logicModels logicmodel();
}
