package pages;

import static com.codeborne.selenide.appium.SelenideAppium.$;

import com.codeborne.selenide.appium.SelenideAppiumElement;
import io.appium.java_client.AppiumBy;


public class HomePage {

    SelenideAppiumElement loginButton = $(AppiumBy.accessibilityId("Login"));

    public LoginPage openLogin() {
        loginButton.tap();
        return new LoginPage();
    }
}