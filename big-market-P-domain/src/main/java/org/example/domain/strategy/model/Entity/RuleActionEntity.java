package org.example.domain.strategy.model.Entity;

import lombok.*;
import org.example.domain.strategy.model.valobj.RuleLogicCheckTypeVO;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RuleActionEntity <T extends RuleActionEntity.RaffleEntity>{
    private  String code = RuleLogicCheckTypeVO.ALLOW.getCode();
    private  String info = RuleLogicCheckTypeVO.ALLOW.getInfo();
    private String ruleModel;
    private T data;

    static public class RaffleEntity {

    }
    //抽奖之前
    @EqualsAndHashCode(callSuper = true)
    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    static public class RaffleBeforeEntity extends RaffleEntity {
        /**
         * 策略Id
         */
        private Long strategyId;;
        /**
         *权重key
         */
        private String ruleWeightValueKey;
        /**
         * 奖品Id
         */
        private Integer awardId;

    }
    //抽奖之中
    static public class RaffleCenterEntity extends RaffleEntity {

    }
    //抽奖之后
    static public class RaffleAfterEntity extends RaffleEntity {

    }
}
