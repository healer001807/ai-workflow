package com.vv.autoaiworkflow.service;

import dev.langchain4j.service.AiServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author kw
 * @program auto-ai-workflow
 * @description
 * @create 2025 - 08 - 03 17:51
 **/
@Service
public class ToolOrchestrator {


    @Autowired
    private AIServiceSelector airplanesSelector;

    public String execute(String userInput, List<Object> tools) {
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(airplanesSelector.getActiveModel())
                .tools(tools)
                .build();

        return assistant.process(userInput);
    }

    interface Assistant {
        String process(String userMessage);
    }
}
