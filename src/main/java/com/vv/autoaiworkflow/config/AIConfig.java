package com.vv.autoaiworkflow.config;

import com.vv.autoaiworkflow.service.AIServiceSelector;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author kw
 * @program auto-ai-workflow
 * @description
 * @create 2025 - 08 - 03 15:38
 **/
@Configuration
public class AIConfig {

    @Bean
    public OpenAiChatModel chatLanguageModel(AIServiceSelector aiServiceSelector) {
        return aiServiceSelector.getActiveModel();
    }
}
