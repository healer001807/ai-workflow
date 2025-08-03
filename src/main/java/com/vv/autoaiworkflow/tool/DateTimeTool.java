package com.vv.autoaiworkflow.tool;

import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @author kw
 * @program auto-ai-workflow
 * @description
 * @create 2025 - 08 - 03 15:45
 **/
@Slf4j
@Component
public class DateTimeTool {

    @Tool("获取当前系统时间")
    public Object dateTime() {
        log.info("获取当前系统时间");
        return LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }
}
