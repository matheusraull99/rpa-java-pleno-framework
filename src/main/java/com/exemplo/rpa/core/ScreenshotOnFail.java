package com.exemplo.rpa.core;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Supplier;

public final class ScreenshotOnFail {
    private static final Logger log = LoggerFactory.getLogger(ScreenshotOnFail.class);
    private ScreenshotOnFail() {}

    public static <T> T execute(String botName, WebDriver driver, Supplier<T> action) {
        String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH-mm-ss"));
        Path runDir = Paths.get(AppConfig.get("rpa.runs.dir"), ts + "_" + botName);
        try { Files.createDirectories(runDir); } catch (Exception ignored) {}

        try {
            T result = action.get();
            log.info("bot_ok bot={} runDir={}", botName, runDir);
            return result;
        } catch (Exception e) {
            try {
                byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Files.write(runDir.resolve("screenshot.png"), png);
                Files.writeString(runDir.resolve("page_source.html"), driver.getPageSource());
                Files.writeString(runDir.resolve("error.txt"), e.toString());
            } catch (Exception ignored) {}
            log.error("bot_fail bot={} runDir={} error={}", botName, runDir, e.toString());
            throw new RuntimeException(e);
        }
    }
}
