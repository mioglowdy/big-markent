package org.example.domain.strategy.model.Entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.swing.plaf.basic.BasicIconFactory;
import java.math.BigDecimal;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StrategyAwardEntity {
    /**抽奖策略Id**/
    private Long strategyId;
    /**奖品Id**/
    private Integer awardId;
    /**奖品总库存**/
    private Integer awardCount;
    /**奖品剩余库存数量**/
    private Integer awardCountSurplus;
    /**奖品抽中概率**/
    private BigDecimal awardRate;
}
