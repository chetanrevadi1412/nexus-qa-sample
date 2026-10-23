package com.example.shop.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class CartScreen {

    private static final String ROW_PREFIX = "cart_row_";

    private final AppiumDriver driver;

    public CartScreen(AppiumDriver driver) {
        this.driver = driver;
    }

    public void addFirstProduct() {
        driver.findElement(AppiumBy.accessibilityId("product_0_add")).click();
    }

    public int itemCount() {
        return Integer.parseInt(driver.findElement(By.id("com.example.shop:id/cart_count")).getText());
    }

    // Built at runtime on purpose: Nexus QA records this as <computed>, HIGH risk.
    public boolean hasRow(String sku) {
        return !driver.findElements(By.id(ROW_PREFIX + sku)).isEmpty();
    }

    public void checkout() {
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Checkout\")")).click();
    }
}
