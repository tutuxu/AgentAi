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
@ApiModel(value = "GetStockDetailDto" ,description = "获取股票详情请求参数")
public class GetStockDetailDto implements Serializable {

    /**
     * 股票代码
     */
    @ApiModelProperty(value = "股票代码")
    private String code;

    /**
     * 市场代码 0:沪市 1:深市
     */
    @ApiModelProperty(value = "市场代码")
    private String setCode;

    /**
     * 统计参数
     */
    @ApiModelProperty(value = "统计参数")
    private String statParam;

    /**
     * 行情信息
     */
    @ApiModelProperty(value = "行情信息")
    private String hasHQInfo;

    /**
     * 扩展信息
     */
    @ApiModelProperty(value = "扩展信息")
    private String hasExInfo;

    /**
     * 盘口信息
     */
    @ApiModelProperty(value = "盘口信息")
    private String bspNum;

    /**
     * 引申信息
     */
    @ApiModelProperty(value = "引申信息")
    private String hasProInfo;

    /**
     * 统计信息
     */
    @ApiModelProperty(value = "统计信息")
    private String hasStatInfo;

    /**
     * 计算信息
     */
    @ApiModelProperty(value = "计算信息")
    private String hasCalcInfo;

    /**
     * 财务信息
     */
    @ApiModelProperty(value = "财务信息")
    private String hasCwInfo;
}
