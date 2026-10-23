package com.example.shop.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

public class LoginPage {

    @AndroidFindBy(id = "com.example.shop:id/email")
    @iOSXCUITFindBy(accessibility = "email")
    private WebElement email;

    @AndroidFindBy(id = "com.example.shop:id/password")
    @iOSXCUITFindBy(accessibility = "password")
    private WebElement password;

    @AndroidFindBy(accessibility = "sign_in_button")
    private WebElement signIn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Invalid email or password']")
    private WebElement error;

    private final AppiumDriver driver;

    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void signIn(String user, String pass) {
        email.sendKeys(user);
        password.sendKeys(pass);
        signIn.click();
    }

    public boolean errorShown() {
        return error.isDisplayed();
    }
}
