package tests;

import org.junit.jupiter.api.Test;
import static data.TestData.*;
import core.BaseTest;

import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    HomePage home = new HomePage();

    @Test
    void loginTest() {
        home.openLogin()
                .login(EMAIL, PASSWORD)
                .checkSuccessAlert();
    }
}
