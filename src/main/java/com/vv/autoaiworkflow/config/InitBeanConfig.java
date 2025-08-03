package com.vv.autoaiworkflow.config;

import com.vv.autoaiworkflow.tool.DateTimeTool;
import com.vv.autoaiworkflow.tool.JiraTool;
import com.vv.autoaiworkflow.tool.SlackTool;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author kw
 * @program auto-ai-workflow
 * @description
 * @create 2025 - 08 - 03 15:48
 **/
@Component
public class InitBeanConfig {
    @Bean
    public List<Object> registeredTools(
            JiraTool jiraTool,
            SlackTool slackTool,
            DateTimeTool dateTimeTool) {
        return List.of(jiraTool, slackTool, dateTimeTool);
    }
}
