package com.bugFactory.aiagent.aidemo.common.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ApiModel(value = "获取A股数据列表请求参数")
public class FindAListDto implements Serializable {

    /**
     * 排序字段
     */
    @ApiModelProperty(value = "排序字段")
    private String sort;

    /**
     * 页码
     */
    @ApiModelProperty(value = "页码")
    private String page;

    /**
     * 每页数量
     */
    @ApiModelProperty(value = "每页数量")
    private String limit;

    /**
     * 市场代码
     */
    @ApiModelProperty(value = "市场代码")
    private String market;

    /**
     * 排序顺序
     */
    @ApiModelProperty(value = "排序顺序")
    private String asc;
}
