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
 * @create 2025 - 08 - 03 15:39
 **/
@Configuration
public class OpenAIConfig {
    @Value("${ai.workflow.openai.api-key}")
    private String apiKey;

    @Value("${ai.workflow.openai.model}")
    private String model;

    @Value("${ai.workflow.openai.temperature}")
    private double temperature;

    @Value("${ai.workflow.openai.timeout}")
    private Duration timeout;

    @Bean
//    @ConditionalOnProperty(name = "ai.workflow.provider", havingValue = "openai")
    public OpenAiChatModel openAiChatModel() {
        return OpenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName(model)
                .temperature(temperature)
                .timeout(timeout)
                .build();
    }
}
