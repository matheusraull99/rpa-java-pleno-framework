package com.exemplo.rpa.bots;

import com.exemplo.rpa.core.AppConfig;
import com.exemplo.rpa.core.BrowserFactory;
import com.exemplo.rpa.core.ScreenshotOnFail;
import com.exemplo.rpa.pages.InventoryPage;
import com.exemplo.rpa.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SauceDemoBot {
    private static final Logger log = LoggerFactory.getLogger(SauceDemoBot.class);

    public static void main(String[] args) {
        WebDriver driver = BrowserFactory.create();
        try {
            ScreenshotOnFail.execute("sauce_demo", driver, () -> {
                var inventory = new LoginPage(driver)
                    .open(AppConfig.get("rpa.url"))
                    .loginAs(AppConfig.get("rpa.user"), AppConfig.get("rpa.password"));

                var produtos = inventory.listarProdutos();
                log.info("produtos_listados qtd={} primeiro={}", produtos.size(), produtos.getFirst());
                return produtos;
            });
        } finally {
            driver.quit();
        }
    }
}
