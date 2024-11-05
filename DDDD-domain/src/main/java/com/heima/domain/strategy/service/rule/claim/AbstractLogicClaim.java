package com.heima.domain.strategy.service.rule.claim;

public abstract class AbstractLogicClaim implements ILogicClaim{
    protected ILogicClaim next;

    @Override
    public ILogicClaim next() {
        return next;
    }

    @Override
    public ILogicClaim appenNext(ILogicClaim next) {
        this.next = next;
        return next;
    }


}
