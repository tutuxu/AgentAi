package com.bugFactory.aiagent.aidemo.common.utils;

import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * JSON字符串格式化工具类，当前用于格式化详情数据
 *
 * @author xuyh
 * @date 2025-08-20
 */
@Component
@Slf4j
public class JSONStringFormatterUtil {

    /**
     * 格式化JSON字符串
     * 去除反斜杠和指定的双引号
     *
     * @param jsonString 原始字符串
     * @return 格式化后的字符串
     * @author xuyh
     * @date 2025-08-20
     */
    public static String formatJsonSting(String jsonString){
        if (StrUtil.isBlank(jsonString)){
            throw new IllegalArgumentException("JSON字符串不能为空");
        }

        try{
            String step1 = jsonString.replaceAll("\\\\", "");
            String step2 = removeFirstQuoteAfterResult(step1);
            String step3 = removeQuoteBeforeLastBrace(step2);

            return step3;
        }catch (Exception e){
            log.error("格式化JSON字符串失败:{}", e.getMessage());
            throw new RuntimeException("格式化JSON字符串失败", e);
        }
    }

    /**
     * 移除result:后的第一个双引号
     * @param jsonString 原始字符串
     * @return {@link String} 格式化后的字符串
     * @author xuyh
     * @date 2025-08-20
     */
    private static String removeFirstQuoteAfterResult(String jsonString){
        // 查找"result:"后的第一个双引号
        int resultIndex = jsonString.indexOf("\"result\":");
        if (resultIndex == -1){
            log.warn("未找到result字段");
            throw new RuntimeException("响应数据错误,未找到result字段");
        }

        int quoteIndex = jsonString.indexOf('"' , resultIndex+8);
        if (quoteIndex == -1) {
            log.warn("响应数据错误，未找到quote");
            throw new RuntimeException("响应数据错误，未找到quote");
        }

        return jsonString.substring(0,quoteIndex) + jsonString.substring(quoteIndex+1);
    }

    /**
     * 移除最后一个大括号前的双引号
     *
     * @param jsonString 原始字符串
     * @return {@link String} 格式化后的字符串
     * @author xuyh
     * @date 2025-08-20
     */
    private static String removeQuoteBeforeLastBrace(String jsonString){
        int lastBraceIndex = jsonString.lastIndexOf('}');
        if (lastBraceIndex == -1){
            log.warn("响应数据错误，未找到右花括号");
            throw new RuntimeException("响应数据错误，未找到右花括号");
        }

        int quoteIndex = jsonString.lastIndexOf('"', lastBraceIndex -1);
        if (quoteIndex == -1){
            log.warn("响应数据错误，未找到最后一个}前的双引号");
            throw new RuntimeException("响应数据错误，未找到最后一个}前的双引号");
        }

        return jsonString.substring(0,quoteIndex) + jsonString.substring(quoteIndex+1);
    }
}
