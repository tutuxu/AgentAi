package com.bugFactory.aiagent.aidemo.common.dto;

import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ApiModel(value = "AgentInteractionDto", description = "智能体交互请求参数")
public class AgentInteractionDto implements Serializable {

    /**
     * 用户输出
     */
    private String question;

    /**
     * 日期深度（天）
     */
    private String timeFrame;
}
