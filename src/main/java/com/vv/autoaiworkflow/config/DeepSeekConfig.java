package com.vv.autoaiworkflow.config;

import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

/**
 * @author kw
 * @program auto-ai-workflow
 * @description
 * @create 2025 - 08 - 03 15:40
 **/
@Configuration
public class DeepSeekConfig {
    @Value("${ai.workflow.deepseek.base-url}")
    private String baseUrl;

    @Value("${ai.workflow.deepseek.api-key}")
    private String apiKey;

    @Value("${ai.workflow.deepseek.model}")
    private String model;

    @Value("${ai.workflow.deepseek.temperature}")
    private double temperature;

    @Value("${ai.workflow.deepseek.timeout}")
    private Duration timeout;

    @Bean
    @ConditionalOnProperty(name = "ai.workflow.provider", havingValue = "deepseek")
    public OpenAiChatModel deepSeekChatModel() {
        return OpenAiChatModel.builder()
                .baseUrl(baseUrl)
                .apiKey(apiKey)
                .modelName(model)
                .temperature(temperature)
                .timeout(timeout)
                .build();
    }
}
