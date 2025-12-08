package org.example.domain.strategy.service.armory;

/**
 * 初始化装配计算，装配策略
 */
public interface IStrategyArmory {
    /**
     * 装配抽奖策略配置
     */
    boolean assembleLotteryStrategy(Long strategyId);

}
