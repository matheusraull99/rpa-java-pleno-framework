package com.exemplo.rpa.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

public final class BrowserFactory {
    private BrowserFactory() {}

    public static WebDriver create() {
        WebDriverManager.chromedriver().setup();
        var opts = new ChromeOptions();
        if (AppConfig.getBool("rpa.headless")) opts.addArguments("--headless=new");
        opts.addArguments(
            "--disable-blink-features=AutomationControlled",
            "--window-size=1366,768",
            "--lang=pt-BR"
        );
        WebDriver driver = new ChromeDriver(opts);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        return driver;
    }
}
