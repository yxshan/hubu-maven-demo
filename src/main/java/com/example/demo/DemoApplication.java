package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 应用入口。
 * <p>
 * 通过 {@code @SpringBootApplication} 启用自动配置和组件扫描，
 * 扫描范围覆盖 {@code com.example.demo} 及其所有子包。
 * <p>
 * 启动时 {@link com.example.demo.start.LogToolRunner} 会自动运行，
 * 演示 {@link com.example.demo.start.LogTool} 的 info / warn / error 三种日志输出。
 */
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

}
