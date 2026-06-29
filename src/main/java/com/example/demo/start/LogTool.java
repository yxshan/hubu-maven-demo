package com.example.demo.start;

public class LogTool {
    private String prefix;
    private boolean enabled;

    public LogTool(LogToolProperties properties) {
        this.prefix = properties.getPrefix();
        this.enabled = properties.getEnabled();
    }

    public void info(String message) {
        if (enabled) {
            System.out.println(prefix + "[INFO]+" + message);
        }
    }

    public void warn(String message) {
        if (enabled) {
            System.out.println(prefix + "[WARN]+" + message);
        }
    }

    public void error(String message) {
        if (enabled) {
            System.out.println(prefix + "[ERROR]+" + message);
        }
    }
}
