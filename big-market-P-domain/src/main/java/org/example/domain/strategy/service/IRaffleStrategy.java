package org.example.domain.strategy.service;

import org.example.domain.strategy.model.Entity.RaffleAwardEntity;
import org.example.domain.strategy.model.Entity.RaffleFactorEntity;

/**
 * 抽奖策略接口
 */
public interface IRaffleStrategy {
    /**
     * 执行抽奖：抽奖因子入参，执行抽奖计算，返回奖品
     */
    public RaffleAwardEntity performRaffle(RaffleFactorEntity raffleFactor);
}
