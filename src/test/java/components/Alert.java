package components;

import static com.codeborne.selenide.appium.SelenideAppium.$;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.appium.SelenideAppiumElement;

import org.openqa.selenium.By;

public class Alert {
    private final SelenideAppiumElement title =
            $(By.id("com.wdiodemoapp:id/alert_title"));

    private final SelenideAppiumElement message =
            $(By.id("android:id/message"));

    private final SelenideAppiumElement okBtn =
            $(By.id("android:id/button1"));

    public Alert shouldHaveTitle(String text) {
        title.shouldHave(Condition.text(text));
        return this;
    }

    public Alert shouldHaveMessage(String text) {
        message.shouldHave(Condition.text(text));
        return this;
    }

    public void close() {
        okBtn.tap();
        title.shouldNot(Condition.exist);
    }
}

