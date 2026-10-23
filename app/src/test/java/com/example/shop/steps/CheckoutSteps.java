package com.example.shop.steps;

import com.example.shop.pages.CartScreen;
import com.example.shop.pages.LoginPage;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CheckoutSteps {

    private AppiumDriver driver;

    @Given("I am signed in as {string}")
    public void signedInAs(String user) {
        new LoginPage(driver).signIn(user, "correct-horse");
    }

    @When("I add the first product to my cart")
    public void addFirstProduct() {
        new CartScreen(driver).addFirstProduct();
    }

    @When("I check out")
    public void checkOut() {
        new CartScreen(driver).checkout();
    }

    @Then("my cart shows {int} item(s)")
    public void cartShows(int count) {
        assertEquals(count, new CartScreen(driver).itemCount());
    }
}
