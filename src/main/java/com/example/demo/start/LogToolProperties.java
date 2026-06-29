package com.example.demo.start;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * LogTool 的配置属性类。
 * <p>
 * 通过 {@code @ConfigurationProperties(prefix = "custom.log")} 绑定
 * application.properties 中以 {@code custom.log} 为前缀的配置项。
 * <p>
 * 可配置项：
 * <ul>
 * <li>{@code custom.log.prefix} —— 日志前缀，默认 {@code [DEFAULT]}</li>
 * <li>{@code custom.log.enabled} —— 是否启用日志输出，默认 {@code true}</li>
 * </ul>
 */
@ConfigurationProperties(prefix = "custom.log")
public class LogToolProperties {

    private String prefix = "[DEFAULT]";

    private boolean enabled = true;

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
