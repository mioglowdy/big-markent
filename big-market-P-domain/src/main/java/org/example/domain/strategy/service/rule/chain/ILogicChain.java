package org.example.domain.strategy.service.rule.chain;

/**
 * 抽奖策略规则责任链接口
 */
public interface ILogicChain extends ILogicChainArmory{
    /**
     * 责任链接口
     * @param userId
     * @param strategyId
     */
    Integer logic(String userId ,Long strategyId);
}
