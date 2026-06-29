package com.example.demo.start;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name = "custom.log.enabled", havingValue = "true", matchIfMissing = true)
@EnableConfigurationProperties
public class LogToolAutoConfig {
    @Bean
    @ConditionalOnMissingBean(LogTool.class)
    public LogTool logTool(LogToolProperties logToolProperties) {
        return new LogTool(logToolProperties);
    }
}
