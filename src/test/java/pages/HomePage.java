package pages;

import elements.BaseElement;
import io.appium.java_client.AppiumBy;


public class HomePage {

    BaseElement loginButton = new BaseElement(AppiumBy.accessibilityId("Login"));

    public LoginPage openLogin() {
        loginButton.tap();
        return new LoginPage();
    }
}