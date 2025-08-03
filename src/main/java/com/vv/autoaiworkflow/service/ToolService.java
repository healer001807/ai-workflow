package com.vv.autoaiworkflow.service;

import com.vv.autoaiworkflow.tool.*;
import dev.langchain4j.agent.tool.ToolSpecification;
import dev.langchain4j.agent.tool.ToolSpecifications;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * @author kw
 * @program auto-ai-workflow
 * @description
 * @create 2025 - 08 - 03 15:31
 **/

@Service
public class ToolService {
    /**
     * 获取工具规范列表
     *
     * @param toolInstance 带有@Tool注解的工具实例
     * @return 工具规范列表
     */
    public List<ToolSpecification> getToolSpecs(Object toolInstance) {
        return ToolSpecifications.toolSpecificationsFrom(toolInstance);
    }

    public List<List<ToolSpecification>> getAllToolSpecifications() {
        return tools.values().stream()
                .map(ToolSpecifications::toolSpecificationsFrom)
                .collect(Collectors.toList());
    }

    public List<ToolSpecification> getAllToolSpecificationsV1() {
        return toolSpecifications;
    }

    @Autowired
    private ToolOrchestrator orchestrator;


    public String executeWithAI(String userPrompt) {
        return orchestrator.execute(userPrompt, objects);
    }


    @Autowired
    private ApplicationContext applicationContext;

    private static List<ToolSpecification> toolSpecifications = new LinkedList<>();
    //    @Autowired
    private Map<String, WorkflowTools> tools = new ConcurrentHashMap<>();

    private static List<Object> objects = new LinkedList<>();

    @PostConstruct
    public void init() throws Exception {
        objects.add(new DateTimeTool());
        objects.add(new JiraTool());
        objects.add(new SlackTool());
        List<ToolSpecification> toolSpecifications1 = ToolSpecifications.toolSpecificationsFrom(applicationContext.getBean(JiraTool.class));
        System.out.println("=====>" + toolSpecifications1);
        toolSpecifications.add(toolSpecifications1.get(0));
        toolSpecifications1 = ToolSpecifications.toolSpecificationsFrom(applicationContext.getBean(SlackTool.class));
        toolSpecifications.add(toolSpecifications1.get(0));
        toolSpecifications1 = ToolSpecifications.toolSpecificationsFrom(applicationContext.getBean(DateTimeTool.class));
        toolSpecifications.add(toolSpecifications1.get(0));
        System.out.println(toolSpecifications);
        // 转为  List<ToolSpecification>
//        toolSpecifications.add(ToolSpecifications.toolSpecificationFrom(JiraTool.class.getEnclosingMethod()));
//        toolSpecifications.add(ToolSpecifications.toolSpecificationFrom(SlackTool.class.getEnclosingMethod()));
//        for (Map.Entry<String, WorkflowTools> toolsEntry : tools.entrySet()) {
//            Method method = toolsEntry.getValue().getClass().getMethod("execute", Map.class);
//            ToolSpecification toolSpecification = ToolSpecifications.toolSpecificationFrom(method);
//            toolSpecifications.add(toolSpecification);
//        }
    }
}