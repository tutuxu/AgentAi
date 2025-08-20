package com.bugFactory.aiagent.aidemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class ApiKeyConfig {

    @Bean
    ApiKeyConfig apiKeyConfig() {
        return new ApiKeyConfig();
    }

    public String getApiKey() {
        return "sk-54f69909d65f4f9cb6d2b43f887b570e";
    }
}
