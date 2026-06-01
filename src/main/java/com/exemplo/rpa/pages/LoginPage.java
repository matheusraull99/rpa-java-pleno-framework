package com.exemplo.rpa.pages;

import com.exemplo.rpa.core.WaitHelpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private static final By USER  = By.id("user-name");
    private static final By PASS  = By.id("password");
    private static final By LOGIN = By.id("login-button");

    private final WebDriver driver;

    public LoginPage(WebDriver driver) { this.driver = driver; }

    public LoginPage open(String url) { driver.get(url); return this; }

    public InventoryPage loginAs(String user, String password) {
        WaitHelpers.untilVisible(driver, USER, 10).sendKeys(user);
        driver.findElement(PASS).sendKeys(password);
        driver.findElement(LOGIN).click();
        WaitHelpers.untilUrlContains(driver, "/inventory.html", 10);
        return new InventoryPage(driver);
    }
}
