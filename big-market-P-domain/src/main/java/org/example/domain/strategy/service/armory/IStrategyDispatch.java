package org.example.domain.strategy.service.armory;

public interface IStrategyDispatch {
    /**
    * 获取抽奖策略的随机结果
    */
    Integer getRandomAward(Long strategyId);

    Integer getRandomAward(Long strategyId,String ruleWeightValue);

}
