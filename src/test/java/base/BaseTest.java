package base;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.appium.SelenideAppium;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;

import io.appium.java_client.android.AndroidDriver;

public class BaseTest {

    @BeforeAll
    static void setup() {

        DesiredCapabilities caps = new DesiredCapabilities();

        File app = new File("src/test/resources/apks/wdio.native.apk");
        caps.setCapability("platformName", "Android");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:deviceName", "Android Emulator");
        caps.setCapability("appium:udid", "emulator-5554");
        caps.setCapability("appium:app", app.getAbsolutePath());
        caps.setCapability("appium:noReset", true);

        Configuration.browser = AndroidDriver.class.getName();
        Configuration.remote = "http://127.0.0.1:4723";
        Configuration.browserCapabilities = caps;

        Configuration.timeout = 15000;
        Configuration.browserSize = null;
    }

    @BeforeEach
    void launchApp() {
        SelenideAppium.launchApp();
    }
}