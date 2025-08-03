package com.vv.autoaiworkflow.controller;

import com.vv.autoaiworkflow.service.ToolOrchestrator;
import com.vv.autoaiworkflow.service.ToolService;
import dev.langchain4j.agent.tool.ToolSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * @author kw
 * @program auto-ai-workflow
 * @description
 * @create 2025 - 08 - 03 15:46
 **/
@RestController
@RequestMapping("/api/ai")
public class AIController {

    @Autowired
    private ToolService toolService;


    @PostMapping("/execute")
    public String executeWorkflow(@RequestBody String userPrompt) {
        return toolService.executeWithAI(userPrompt);
    }

    @GetMapping
    public List<ToolSpecification> listAllTools() {
        return toolService.getAllToolSpecificationsV1();
    }

    @GetMapping("/jira-specs")
    public List<ToolSpecification> getJiraToolSpecs(Object jiraTool) {
        return toolService.getToolSpecs(jiraTool);
    }
}
