package core;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import config.DriverConfig;
import pages.HomePage;

public class BaseTest {
    protected HomePage home;

    @BeforeAll
    static void setup() {
        Configuration.browser = DriverConfig.class.getName();
        Configuration.timeout = 10000;
        Configuration.savePageSource = false;
        Configuration.reportsFolder = "build/reports/tests";
    }

    @BeforeEach
    void startDriver() {

        WebDriverRunner.setWebDriver(
                new DriverConfig().createDriver(null)
        );

        home = new HomePage();
    }

    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }
}