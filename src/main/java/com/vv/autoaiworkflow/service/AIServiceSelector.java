package com.vv.autoaiworkflow.service;

import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * @author kw
 * @program auto-ai-workflow
 * @description
 * @create 2025 - 08 - 03 15:28
 **/
@Service
public class AIServiceSelector {

    private final OpenAiChatModel openAiChatModel;
    private final OpenAiChatModel deepSeekChatModel;
    private final String activeProvider;

    public AIServiceSelector(
            @Value("${ai.workflow.provider}") String activeProvider,
            @Qualifier("openAiChatModel") OpenAiChatModel openAiChatModel,
            @Qualifier("deepSeekChatModel") OpenAiChatModel deepSeekChatModel) {
        this.activeProvider = activeProvider;
        this.openAiChatModel = openAiChatModel;
        this.deepSeekChatModel = deepSeekChatModel;
    }

    public OpenAiChatModel getActiveModel() {
        return switch (activeProvider) {
            case "openai" -> openAiChatModel;
            case "deepseek" -> deepSeekChatModel;
            default -> throw new IllegalArgumentException("Unsupported AI provider: " + activeProvider);
        };
    }
}
