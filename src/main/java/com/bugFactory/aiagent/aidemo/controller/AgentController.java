package com.bugFactory.aiagent.aidemo.controller;


import com.bugFactory.aiagent.aidemo.common.dto.AgentInteractionDto;
import com.bugFactory.aiagent.aidemo.common.vo.Result;
import com.bugFactory.aiagent.aidemo.common.dto.FindAListDto;
import com.bugFactory.aiagent.aidemo.service.AgentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.awt.*;

/**
 * 智能体接口
 *
 * @author xuyh
 * @date 2025.08.18
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/agent")
@Api(tags = "智能体接口", value = "AgentController")
public class AgentController {

    @Autowired
    private AgentService agentService;

    /**
     * 获取A股排名列表
     * @author xuyh
     * @data 2025.08.20
     */
    @ApiOperation(value = "获取A股数据列表", notes = "获取A股数据列表")
    @RequestMapping(value = "/findAList", method = RequestMethod.POST)
    public Result<?> findAList(@RequestBody FindAListDto findAListDto) {
        try {
            return Result.success(agentService.findAList(findAListDto));
        } catch (Exception e) {
            log.error("获取A股数据列表失败", e);
            return Result.error("获取A股数据列表失败");
        }
    }

    /**
     * 和智能体进行交互，获得一个SseEmitter用于实现AI的流式输出
     * @author xuyh
     * @data 2025.08.20
     */
    @ApiOperation(value = "和智能体进行交互", notes = "和智能体进行交互")
    @RequestMapping(value = "/AgentInteraction", method = RequestMethod.POST, produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter AgentInteraction(@RequestBody AgentInteractionDto agentInteractionDto) {
        return agentService.agentInteraction(agentInteractionDto);
    }


}
