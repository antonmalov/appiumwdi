package pages;

import com.codeborne.selenide.appium.SelenideAppiumElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.appium.SelenideAppium.$;
import static io.appium.java_client.AppiumBy.accessibilityId;

import org.openqa.selenium.By;

public class LoginPage {

    SelenideAppiumElement email = $(accessibilityId("input-email"));

    SelenideAppiumElement password = $(accessibilityId("input-password"));

    SelenideAppiumElement loginButton = $(accessibilityId("button-LOGIN"));

    SelenideAppiumElement alertTitle = $(By.id("com.wdiodemoapp:id/alert_title"));

    SelenideAppiumElement alertMessage = $(By.id("android:id/message"));

    SelenideAppiumElement alertOkButton = $(By.id("android:id/button1"));

    public LoginPage login(String emailValue, String passwordValue) {

        email.sendKeys(emailValue);
        password.sendKeys(passwordValue);
        loginButton.click();

        return this;
    }

    public void checkSuccessAlert() {

        alertTitle.shouldHave(text("Success"));
        alertMessage.shouldHave(text("You are logged in!"));
        alertOkButton.click();
        alertTitle.should(disappear);
    }
}