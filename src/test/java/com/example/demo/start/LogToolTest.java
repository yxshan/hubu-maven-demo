package com.example.demo.start;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class LogToolTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void infoShouldPrintWhenEnabled() {
        LogToolProperties props = new LogToolProperties();
        props.setEnabled(true);
        props.setPrefix("[TEST]");
        LogTool log = new LogTool(props);

        log.info("hello");

        assertTrue(outContent.toString().contains("[TEST] [INFO] hello"));
    }

    @Test
    void warnShouldPrintWhenEnabled() {
        LogToolProperties props = new LogToolProperties();
        props.setEnabled(true);
        props.setPrefix("[TEST]");
        LogTool log = new LogTool(props);

        log.warn("caution");

        assertTrue(outContent.toString().contains("[TEST] [WARN] caution"));
    }

    @Test
    void errorShouldPrintWhenEnabled() {
        LogToolProperties props = new LogToolProperties();
        props.setEnabled(true);
        props.setPrefix("[TEST]");
        LogTool log = new LogTool(props);

        log.error("fail");

        assertTrue(outContent.toString().contains("[TEST] [ERROR] fail"));
    }

    @Test
    void infoShouldNotPrintWhenDisabled() {
        LogToolProperties props = new LogToolProperties();
        props.setEnabled(false);
        LogTool log = new LogTool(props);

        log.info("should not appear");

        assertEquals("", outContent.toString());
    }

    @Test
    void warnShouldNotPrintWhenDisabled() {
        LogToolProperties props = new LogToolProperties();
        props.setEnabled(false);
        LogTool log = new LogTool(props);

        log.warn("should not appear");

        assertEquals("", outContent.toString());
    }

    @Test
    void errorShouldNotPrintWhenDisabled() {
        LogToolProperties props = new LogToolProperties();
        props.setEnabled(false);
        LogTool log = new LogTool(props);

        log.error("should not appear");

        assertEquals("", outContent.toString());
    }

    @Test
    void defaultPrefixIsDEFAULT() {
        LogToolProperties props = new LogToolProperties();
        props.setEnabled(true);
        LogTool log = new LogTool(props);

        log.info("msg");

        assertTrue(outContent.toString().contains("[湖北大学教学系统] [INFO] msg"));
    }

    @Test
    void customPrefixIsUsed() {
        LogToolProperties props = new LogToolProperties();
        props.setEnabled(true);
        props.setPrefix("[CUSTOM]");
        LogTool log = new LogTool(props);

        log.info("msg");

        assertTrue(outContent.toString().contains("[CUSTOM] [INFO] msg"));
    }
}
