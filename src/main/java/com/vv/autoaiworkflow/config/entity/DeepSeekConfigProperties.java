package com.vv.autoaiworkflow.config.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author kw
 * @program ai-langchain4j2
 * @description
 * @create 2025 - 07 - 05 10:46
 **/
@Configuration
//@ConfigurationProperties(prefix = "deepseek")
@Setter
@Getter
public class DeepSeekConfigProperties {

    /**
     * apikey
     */
    private String apiKey;
    /**
     * 调用基础地址
     */
    private String baseUrl;
    /**
     * 模型名
     */
    private String chatModel;
}
