package com.vv.autoaiworkflow.tool;

import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @author kw
 * @program auto-ai-workflow
 * @description
 * @create 2025 - 08 - 03 16:36
 **/
@Component
public class TestTool implements WorkflowTools {

    @Tool("test")
    @Override
    public Object execute(Map<String, Object> params) {
        return "我是test";
    }
}
