package com.example.shop.tests;

import com.example.shop.pages.LoginPage;
import io.appium.java_client.AppiumDriver;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginTest {

    private AppiumDriver driver;

    @Test
    @Tag("smoke")
    @DisplayName("A registered user can sign in")
    void validUserCanSignIn() {
        LoginPage login = new LoginPage(driver);
        login.signIn("demo@example.com", "correct-horse");
    }

    @Test
    @Tag("regression")
    void wrongPasswordShowsError() {
        LoginPage login = new LoginPage(driver);
        login.signIn("demo@example.com", "wrong");
        assertTrue(login.errorShown());
    }

    @ParameterizedTest
    @Tag("regression")
    @CsvSource({"'', secret", "demo@example.com, ''", "not-an-email, secret"})
    void blankOrMalformedInputIsRejected(String user, String pass) {
        LoginPage login = new LoginPage(driver);
        login.signIn(user, pass);
        assertTrue(login.errorShown());
    }
}
