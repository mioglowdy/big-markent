package org.example.domain.strategy.model.Entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RaffleFactorEntity {

    //用户Id
    private String userId;
    //策略Id
    private Long strategyId;
    /** 奖品ID */
    private Integer awardId;
}
