package com.vv.autoaiworkflow.tool;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

/**
 * @author kw
 * @program auto-ai-workflow
 * @description
 * @create 2025 - 08 - 03 15:44
 **/
@Component
public class SlackTool {

    @Tool("发送消息到Slack频道，参数: channel: 频道名, message: 消息内容")
    public Object slackMessage(@P("channel") String channel, @P("message") String message) {
        // 模拟发送 - 实际应调用Slack API
        return "消息已发送到Slack频道 #" + channel + ": " + message;
    }
}
