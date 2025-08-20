package com.bugFactory.aiagent.aidemo.common.enums;

import lombok.Getter;

@Getter
public enum SortEnum {

    CHANGE_RATE("changeRate","涨跌率"),
    VOLUME("volume","成交量"),
    VALUE("value", "成交额排序"),
    AMPLITUDE("amplitude","振幅"),
    TURN_OVER("turn_over", "换手率"),
    VOLUME_RATIO("volume_ratio","量比"),
    PE("pe","市盈率"),
    PB("pb","市净率"),
    TOTAL_SHARE("totalShare","总市值"),
    CHANGES_5M("changes_5m", "五分钟涨跌幅"),
    AVO_5M("aov_5m", "五分钟振幅"),
    TURNOVER_5M("turnover_5m", "五分钟换手率"),
    CHANGES_5D_AOV_5D_TURNOVER_5D("changes_5d aov_5d turnover_5d","五日数据"),
    CHANGES_20D_AOV_20D_TURNOVER_20D("changes_20d aov_20d turnover_20d","二十日数据");

    private final String name;
    private final String desc;

    SortEnum(String name, String desc){
        this.name = name;
        this.desc = desc;
    }
}
