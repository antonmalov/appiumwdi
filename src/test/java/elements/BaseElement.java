package elements;

import static com.codeborne.selenide.appium.SelenideAppium.$;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.appium.SelenideAppiumElement;

import org.openqa.selenium.By;

public class BaseElement {

    protected SelenideAppiumElement element;

    public BaseElement(By locator) {
        this.element = $(locator);
    }

    public void tap() {
        element.shouldBe(Condition.visible).click();
    }

    public void type(String text) {
        element.shouldBe(Condition.visible).sendKeys(text);
    }

    public void shouldHaveText(String text) {
        element.shouldHave(Condition.text(text));
    }

    public void shouldDisappear() {
        element.shouldNot(Condition.exist);
    }
}