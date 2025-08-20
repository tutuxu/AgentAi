package com.bugFactory.aiagent.aidemo.common.bo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StockBo implements Serializable {
    private String volume;
    private String symbol;
    private String high;
    @JsonProperty("update_time")
    private Long updateTime;
    private String low;
    private String price;
    private String change;
    private String name;
    private String preclose;
    private String changeRate;
    private String value;
    private String open;

    @Override
    public String toString(){
        return "股票信息{" +
                "成交量=" + volume +
                ", 股票代码=" + symbol +
                ", 最高价=" + high +
                ", 更新时间=" + updateTime +
                ", 最低价=" + low +
                ", 当前价格=" + price +
                ", 涨跌=" + change +
                ", 股票名称=" + name +
                ", 昨收价=" + preclose +
                ", 涨跌幅=" + changeRate +
                ", 成交额=" + value +
                ", 开盘价=" + open +
                '}';
    }
}
