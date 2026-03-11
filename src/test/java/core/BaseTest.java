package core;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;

import org.junit.jupiter.api.BeforeAll;

import config.DriverConfig;
import pages.HomePage;

public class BaseTest {

    @BeforeAll
    static void setup() {
        HomePage home = new HomePage();
        Configuration.browser = DriverConfig.class.getName();
        Configuration.timeout = 10000;

        Configuration.savePageSource = false;

        WebDriverRunner.setWebDriver(
                new DriverConfig().createDriver(null)
        );
    }
}