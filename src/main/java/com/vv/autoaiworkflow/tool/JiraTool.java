package com.vv.autoaiworkflow.tool;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

/**
 * @author kw
 * @program auto-ai-workflow
 * @description
 * @create 2025 - 08 - 03 15:42
 **/
@Slf4j
@Component
public class JiraTool {


    @Tool("从Jira获取最近days天的Bug报告")
    public Object jiraTool(@P("days") int days) {
        log.info("从Jira获取最近:{}天的Bug报告", days);
        // 模拟数据 - 实际应调用Jira API
        return List.of(
                "BUG-123: " + LocalDate.now().minusDays(days) + " 发现的登录问题",
                "BUG-124: " + LocalDate.now().minusDays(days) + " 发现的支付问题"
        );
    }
}
