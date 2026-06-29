package com.example.demo.start;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * LogTool 的自动配置类。
 * <p>
 * 生效条件：
 * <ol>
 * <li>{@code custom.log.enabled=true}（或未配置该属性，默认为 true）</li>
 * <li>Spring 容器中不存在用户自定义的 {@link LogTool} bean</li>
 * </ol>
 * <p>
 * 当条件满足时，自动创建 {@link LogTool} bean，并使用
 * {@link LogToolProperties} 中的配置进行初始化。
 * <p>
 * 该配置类已通过
 * {@code META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports}
 * 注册，可被 Spring Boot 自动发现。
 */
@Configuration
@ConditionalOnProperty(name = "custom.log.enabled", havingValue = "true", matchIfMissing = true)
@EnableConfigurationProperties(LogToolProperties.class)
public class LogToolAutoConfiguration {

    /**
     * 创建 LogTool bean。
     *
     * @param logToolProperties 自动绑定的配置属性（前缀：custom.log）
     * @return LogTool 实例
     */
    @Bean
    @ConditionalOnMissingBean(LogTool.class)
    public LogTool logTool(LogToolProperties logToolProperties) {
        return new LogTool(logToolProperties);
    }
}
