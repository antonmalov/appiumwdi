package pages;

import com.codeborne.selenide.appium.SelenideAppiumElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.appium.SelenideAppium.$;
import static io.appium.java_client.AppiumBy.accessibilityId;

import org.openqa.selenium.By;

import components.Alert;

public class LoginPage {

    SelenideAppiumElement email = $(accessibilityId("input-email"));

    SelenideAppiumElement password = $(accessibilityId("input-password"));

    SelenideAppiumElement loginButton = $(accessibilityId("button-LOGIN"));
    Alert alert = new Alert();

    public LoginPage login(String emailValue, String passwordValue) {

        email.sendKeys(emailValue);
        password.sendKeys(passwordValue);
        loginButton.click();

        return this;
    }

    public void checkSuccessAlert() {

        alert.shouldHaveTitle("Success")
                .shouldHaveMessage("You are logged in!")
                .close();
    }
}