package org.example.infrastructure.persistent.po;

import lombok.Data;

import java.util.Date;

@Data
public class Strategy {
    /**主键Id**/
    private Long id;
    /**抽奖策略Id**/
    private Long strategyId;
    /**抽奖策略描述**/
    private String strategyDesc;
    /**规则模型**/
    private String ruleModel;
    /**创建时间**/
    private Date createTime;
    /**更新时间**/
    private Date updateTime;
}
