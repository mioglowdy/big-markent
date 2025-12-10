package org.example.domain.strategy.model.Entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RaffleAwardEntity {
    //策略Id
    private Long strategyId;
    //奖品Id
    private Integer awardId;
    //奖品标识
    private String awardKey;
    //奖品配置信息
    private String awardConfig;
    //奖品描述
    private String awardDesc;
}
