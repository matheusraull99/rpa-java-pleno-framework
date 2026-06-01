package com.exemplo.rpa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage {
    private static final By ITEM       = By.className("inventory_item");
    private static final By ITEM_NAME  = By.className("inventory_item_name");
    private static final By ITEM_PRICE = By.className("inventory_item_price");

    private final WebDriver driver;
    public InventoryPage(WebDriver driver) { this.driver = driver; }

    public List<Produto> listarProdutos() {
        return driver.findElements(ITEM).stream().map(this::toProduto).collect(Collectors.toList());
    }

    private Produto toProduto(WebElement e) {
        return new Produto(e.findElement(ITEM_NAME).getText(), e.findElement(ITEM_PRICE).getText());
    }

    public record Produto(String nome, String preco) {}
}
