package com.bugFactory.aiagent.aidemo.service;

import cn.hutool.core.util.StrUtil;
import com.alibaba.dashscope.app.Application;
import com.alibaba.dashscope.app.ApplicationParam;
import com.alibaba.dashscope.app.ApplicationResult;
import com.alibaba.dashscope.utils.JsonUtils;
import com.bugFactory.aiagent.aidemo.common.bo.StockBo;
import com.bugFactory.aiagent.aidemo.common.constant.ApiConstant;
import com.bugFactory.aiagent.aidemo.common.dto.AgentInteractionDto;
import com.bugFactory.aiagent.aidemo.common.dto.FindAListDto;
import com.bugFactory.aiagent.aidemo.common.dto.GetStockDetailDto;
import com.bugFactory.aiagent.aidemo.common.utils.JSONStringFormatterUtil;
import com.bugFactory.aiagent.aidemo.common.utils.StockDataExtractorUtil;
import io.reactivex.Flowable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** 智能体服务类
 *
 * @author xuyh
 * @date 2025.08.19
 */
@Service
@Slf4j
public class AgentService {

    private final ExecutorService executorService = Executors.newCachedThreadPool();

    /**
     * 获取A股排名列表
     *
     * @param findAListDto 查询A股列表参数
     * @return {@link Object} 排名列表
     */
    public Object findAList(FindAListDto findAListDto)  {
        // 构建自定义参数
        String bizParams = String.format("""
                {
                    "sort": "%s",
                    "page": %s,
                    "limit": %s,
                    "market": "%s",
                    "asc": %s
                }
                """, findAListDto.getSort(), findAListDto.getPage(), findAListDto.getLimit(), findAListDto.getMarket(), findAListDto.getAsc());


        // 构建请求
        ApplicationParam param = ApplicationParam.builder()
                .apiKey(ApiConstant.DASHSCOPE_API_KEY)
                .appId(ApiConstant.AFinList_APP_ID)
                .prompt("获取A股排名列表")
                .bizParams(JsonUtils.parse(bizParams))
                .build();

        Application application = new Application();
        ApplicationResult result;

        // 发送请求并获得响应
        try {
            result = application.call(param);
        } catch (Exception e){
            throw new RuntimeException(e);
        }

        String response = result.getOutput().getText();
        log.info("response:{}",response);

        // 解析获取结果
        List<StockBo> stockList = StockDataExtractorUtil.extractStockList(response);

        if (!CollectionUtils.isEmpty(stockList)){
            for (StockBo stockBo : stockList) {
                log.info("股票信息:{}", stockBo.toString());
            }
        }

        // 组装响应数据
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("stockList", stockList);
        resultMap.put("limit", findAListDto.getLimit());
        resultMap.put("page", findAListDto.getPage());

        return resultMap;
    }

    /**
     * 和智能体进行交互
     *
     * @param agentInteractionDto 智能体交互参数
     * @return {@link SseEmitter} 智能体流式回复
     * @author xuyh
     * @date 2025.08.20
     */
    public SseEmitter agentInteraction(AgentInteractionDto agentInteractionDto) {

        // 构造流式输出
        SseEmitter emitter = new SseEmitter();

        executorService.execute(()-> {
            try{
                // 构造自定义参数
                String bizParams = String.format("""
                    {
                        "question": "%s",
                        "time_frame": "%s"
                    }
                    """, agentInteractionDto.getQuestion(), agentInteractionDto.getTimeFrame());

                // 构造请求
                ApplicationParam param = ApplicationParam.builder()
                        .apiKey(ApiConstant.DASHSCOPE_API_KEY)
                        .appId(ApiConstant.AGENT_APP_ID)
                        .prompt(agentInteractionDto.getQuestion())
                        .bizParams(JsonUtils.parse(bizParams))
                        .build();

                // 获取响应
                Application application = new Application();
                Flowable<ApplicationResult> result =  application.streamCall(param);

                // 发送开始标记
                emitter.send(SseEmitter.event()
                        .name("start")
                        .data("开始生成回复"));

                // 流式发送内容
                StringBuilder fullResponse = new StringBuilder();
                result.blockingForEach(data -> {
                    String text = data.getOutput().getText();
                    log.info("智能体回复:{}", text);
                    if (!StrUtil.isBlank(text)){
                        fullResponse.append(text);
                        try{
                            emitter.send(SseEmitter.event()
                                    .name("content")
                                    .data(text));
                        } catch (Exception e){
                            log.error("发送流式数据失败:{}", e.getMessage());
                        }
                    }
                });

                emitter.send(SseEmitter.event()
                        .name("complete")
                        .data("回复生成完成"));
            } catch (Exception e){
                log.error("智能体交互失败P{}", e.getMessage());
                try {
                    emitter.send(SseEmitter.event()
                            .name("error")
                            .data("生成回复时发送错误:"+e.getMessage()));
                } catch (Exception  error){
                    log.error("发送错误事件失败:{}", error.getMessage());
                }
                throw new RuntimeException(e);
            }
        });

        return emitter;
    }

    /**
     * 获取股票详情
     *
     * @param getStockDetailDto 获取股票详情参数
     * @return {@link Object} 股票详情
     * @author xuyh
     * @date 2025.08.20
     */
    public Object getStockDetail(GetStockDetailDto getStockDetailDto) {
        // 装载自定义参数
        String bizParams = String.format("""
                {
                    "code": "%s",
                    "setcode": "%s",
                    "statParam": "%s",
                    "hasHQInfo": "%s",
                    "hasExInfo": "%s",
                    "bspNum": "%s",
                    "hasProInfo": "%s",
                    "hasStatInfo": "%s",
                    "hasCalcInfo": "%s",
                    "hasCwInfo": "%s"
                }
                """,
                getStockDetailDto.getCode(),
                getStockDetailDto.getSetCode(),
                getStockDetailDto.getStatParam(),
                getStockDetailDto.getHasHQInfo(),
                getStockDetailDto.getHasExInfo(),
                getStockDetailDto.getBspNum(),
                getStockDetailDto.getHasProInfo(),
                getStockDetailDto.getHasStatInfo(),
                getStockDetailDto.getHasCalcInfo(),
                getStockDetailDto.getHasCwInfo());


        // 构建请求
        ApplicationParam param = ApplicationParam.builder()
                .apiKey(ApiConstant.DASHSCOPE_API_KEY)
                .appId(ApiConstant.ASTOCKDETAIL_APP_ID)
                .prompt("获取股票详情")
                .bizParams(JsonUtils.parse(bizParams))
                .build();

        Application application = new Application();
        ApplicationResult result = null;
        // 发送请求并获得响应
        try{
            result = application.call(param);
        } catch (Exception e){
            log.error("获取股票详情失败:{}", e.getMessage());
            throw new RuntimeException(e);
        }

        return JSONStringFormatterUtil.formatJsonSting(result.getOutput().getText());
    }

}
