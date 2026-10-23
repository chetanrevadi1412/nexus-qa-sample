package com.example.shop.tests;

import com.example.shop.pages.CartScreen;
import io.appium.java_client.AppiumDriver;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CartTest {

    private AppiumDriver driver;

    @Test
    @Tag("smoke")
    void addingAProductUpdatesTheBadge() {
        CartScreen cart = new CartScreen(driver);
        cart.addFirstProduct();
        assertEquals(1, cart.itemCount());
    }

    @Test
    @Tag("regression")
    void addedProductAppearsAsARow() {
        CartScreen cart = new CartScreen(driver);
        cart.addFirstProduct();
        assertTrue(cart.hasRow("SKU-001"));
    }
}
