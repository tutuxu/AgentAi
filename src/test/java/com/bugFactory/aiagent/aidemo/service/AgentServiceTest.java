package com.bugFactory.aiagent.aidemo.service;

import com.bugFactory.aiagent.aidemo.common.dto.GetStockDetailDto;

class AgentServiceTest {
    public static void main(String[] args) {
        AgentService agentService = new AgentService();
//        agentService.findAList(FindAListDto.builder()
//                .sort("changeRate")
//                .page("1")
//                .limit("10")
//                .market("hs_a")
//                .asc("0")
//                .build());
//        }

//        agentService.agentInteraction(AgentInteractionDto
//                .builder()
//                .question("请推荐一个A股的股票")
//                .timeFrame("30天")
//                .build()
//        );

        agentService.getStockDetail(GetStockDetailDto.builder()
                .code("000001")
                .setCode("0")
                .statParam("1")
                .hasHQInfo("1")
                .hasExInfo("1")
                .bspNum("1")
                .hasProInfo("1")
                .hasStatInfo("1")
                .hasCalcInfo("1")
                .hasCwInfo("1")
                .build());
    }
}

