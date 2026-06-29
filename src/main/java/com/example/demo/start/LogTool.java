package com.example.demo.start;

/**
 * 简单的日志工具类，输出到 {@link System#out}。
 * <p>
 * 提供三个日志级别的方法：{@link #info(String)}、{@link #warn(String)}、
 * {@link #error(String)}。每条日志都会在控制台打印，格式为：
 * 
 * <pre>
 * {prefix} [级别] 消息
 * </pre>
 * <p>
 * 可通过 {@link LogToolProperties} 设置：
 * <ul>
 * <li>{@code prefix} —— 日志前缀（如 {@code [MYAPP]}）</li>
 * <li>{@code enabled} —— 是否开启输出（false 时所有方法静默返回）</li>
 * </ul>
 * <p>
 * 通常由 {@link LogToolAutoConfiguration} 自动创建并注入 Spring 容器，
 * 消费者直接注入即可使用。
 */
public class LogTool {
    private final String prefix;
    private final boolean enabled;

    /**
     * 通过配置属性构造 LogTool。
     *
     * @param properties 配置属性对象
     */
    public LogTool(LogToolProperties properties) {
        this.prefix = properties.getPrefix();
        this.enabled = properties.isEnabled();
    }

    /**
     * 输出 INFO 级别日志。
     *
     * @param message 日志内容
     */
    public void info(String message) {
        if (enabled) {
            System.out.println(prefix + " [INFO] " + message);
        }
    }

    /**
     * 输出 WARN 级别日志。
     *
     * @param message 日志内容
     */
    public void warn(String message) {
        if (enabled) {
            System.out.println(prefix + " [WARN] " + message);
        }
    }

    /**
     * 输出 ERROR 级别日志。
     *
     * @param message 日志内容
     */
    public void error(String message) {
        if (enabled) {
            System.out.println(prefix + " [ERROR] " + message);
        }
    }
}
