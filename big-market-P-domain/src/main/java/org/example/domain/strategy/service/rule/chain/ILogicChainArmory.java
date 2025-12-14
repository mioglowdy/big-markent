package org.example.domain.strategy.service.rule.chain;

import org.example.domain.strategy.service.rule.filter.impl.ILogicFilter;

/**
 * 责任链装配
 */
public interface ILogicChainArmory {
    ILogicChain next();
    ILogicChain appendNext(ILogicChain next);

}
