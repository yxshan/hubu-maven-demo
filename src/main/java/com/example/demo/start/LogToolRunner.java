package com.example.demo.start;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class LogToolRunner implements CommandLineRunner {

    private final LogTool log;

    public LogToolRunner(LogTool log) {
        this.log = log;
    }

    @Override
    public void run(String... args) {
        System.out.println("========================================");
        System.out.println("开始测试自定义日志工具");
        System.out.println("========================================");

        log.info("这是一条 INFO 级别的测试日志");
        log.warn("这是一条 WARN 级别的警告日志");
        log.error("这是一条 ERROR 级别的错误日志");

        System.out.println("========================================");
        System.out.println("测试完成！请查看上面的日志输出格式");
        System.out.println("========================================");
    }
}
