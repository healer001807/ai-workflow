package com.vv.autoaiworkflow.config;

import com.vv.autoaiworkflow.config.entity.DeepSeekConfigProperties;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static java.time.Duration.ofSeconds;

/**
 * @author kw
 * @program ai-langchain4j2
 * @description
 * @create 2025 - 07 - 05 10:40
 **/
//@Configuration
public class LLMConfig {

//    @Autowired
    private DeepSeekConfigProperties deepSeekConfigProperties;

//    @Bean("deepSeekChatModel")
    public OpenAiChatModel deepSeekChatModel() {
        return OpenAiChatModel.builder()
                .baseUrl(deepSeekConfigProperties.getBaseUrl())
                .apiKey(deepSeekConfigProperties.getApiKey())
                .modelName(deepSeekConfigProperties.getChatModel())
                .logRequests(true)
                .logResponses(true)
                .build();
    }

}
