package com.bugFactory.aiagent.aidemo.common.utils;

import com.bugFactory.aiagent.aidemo.common.bo.StockBo;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 负责将平台返回的数据转化为正常的JSON格式返回给前端
 *
 * @author xuyh
 * @date 2025-08-19
 */
@Component
@Slf4j
public class StockDataExtractorUtil {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 从复杂的JSON字符串中提取list数据
     * @param jsonString 原始字符串
     * @return {@link List}<{@link StockBo}> 股票列表
     */
    public static List<StockBo> extractStockList(String jsonString) {
        try{
            // 解析外层结构
            Map<String, Object> responseMap = objectMapper.readValue(jsonString, new TypeReference<Map<String, Object>>() {});

            // 获取content数据
            List<Map<String, Object>> contentList = (List<Map<String, Object>>) responseMap.get("content");
            if (CollectionUtils.isEmpty(contentList)) {
                throw new IOException("content is empty");
            }

            // 获取content的text字段
            Map<String, Object> text = contentList.get(0);
            String textJson = (String) text.get("text");

            // 解析text字段中的实际JSON数据
            Map<String, Object> textMap = objectMapper.readValue(textJson, new TypeReference<Map<String, Object>>() {});

            // 获取data对象
            Map<String, Object> dataMap = (Map<String, Object>) textMap.get("data");

            List<Map<String, Object>> listData = (List<Map<String, Object>>) dataMap.get("list");

            return objectMapper.convertValue(listData, new TypeReference<List<StockBo>>() {});

        } catch (Exception e){
            log.error("数据转化过程中出现异常:{}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * 从复杂的JSON字符串中提取list数据并返回字符拆形式
     * @param jsonString 原始字符串
     * @return {@link String} 股票列表字符串
     */
    public static String extractStockListString(String jsonString) {
        List<StockBo> stockList = extractStockList(jsonString);
        try{
            return objectMapper.writeValueAsString(stockList);
        } catch (Exception e){
            log.error("数据转化过程中出现异常:{}", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
