package org.example.domain.strategy.service.rule.chain.factory;

import org.example.domain.strategy.model.Entity.StrategyEntity;
import org.example.domain.strategy.repository.IStrategyRepository;
import org.example.domain.strategy.service.rule.chain.ILogicChain;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class DefaultChainFactory {
    private final Map<String, ILogicChain> logicChainGroup;
    protected IStrategyRepository repository;
    public DefaultChainFactory(Map<String,ILogicChain> logicChainGroup,IStrategyRepository repository) {
        this.logicChainGroup = logicChainGroup;
        this.repository = repository;
    }
    /**
     * 根据策略ID来构建责任链
     */
    public ILogicChain openLogicChain(Long StrategyId){
        StrategyEntity strategyEntity = repository.queryStrategyEntityByStrategyId(StrategyId);
        String[] ruleModels = strategyEntity.ruleModels();
        if(null == ruleModels || ruleModels.length == 0){
            return logicChainGroup.get("default");
        }
        ILogicChain logicChain = logicChainGroup.get(ruleModels[0]);
        ILogicChain current = logicChain;
        for (int i = 1; i < ruleModels.length; i++) {
            ILogicChain nextChain = logicChainGroup.get(ruleModels[i]);
            current = current.appendNext(nextChain);
        }
        current.appendNext(logicChainGroup.get("default"));
        return logicChain;
    }
}
