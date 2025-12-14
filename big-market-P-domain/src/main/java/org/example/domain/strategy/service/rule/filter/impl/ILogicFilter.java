package org.example.domain.strategy.service.rule.filter.impl;

import org.example.domain.strategy.model.Entity.RuleActionEntity;
import org.example.domain.strategy.model.Entity.RuleMatterEntity;

/**
 *抽奖规则过滤接口
 */
public interface ILogicFilter<T extends RuleActionEntity.RaffleEntity> {


    RuleActionEntity<T> filter(RuleMatterEntity matter);



}
