package com.exemplo.rpa;

import com.exemplo.rpa.core.BrowserFactory;
import com.exemplo.rpa.pages.InventoryPage;
import com.exemplo.rpa.pages.LoginPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.assertj.core.api.Assertions.assertThat;

class LoginPageTest {
    private WebDriver driver;

    @BeforeEach void up()   { driver = BrowserFactory.create(); }
    @AfterEach  void down() { if (driver != null) driver.quit(); }

    @Test
    void login_padrao_redireciona_e_lista_produtos() {
        InventoryPage inv = new LoginPage(driver)
            .open("https://www.saucedemo.com/")
            .loginAs("standard_user", "secret_sauce");
        assertThat(inv.listarProdutos()).isNotEmpty().hasSize(6);
    }
}
