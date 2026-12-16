package com.demo.tests;

import com.demo.base.BaseTest;
import com.demo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"tomsmith",  "SuperSecretPassword!", "You logged into a secure area!"},
            {"wronguser", "SuperSecretPassword!", "Your username is invalid!"},
            {"tomsmith",  "wrongpassword",        "Your password is invalid!"},
            {"",          "",                     "Your username is invalid!"},
        };
    }

    @Test(dataProvider = "loginData")
    public void verifyLogin(String user, String pass, String expected) {
        LoginPage page = new LoginPage(driver).open(baseUrl);
        page.login(user, pass);
        String actual = page.getMessage();
        Assert.assertTrue(actual.contains(expected),
                "Expected: " + expected + " | Actual: " + actual);
    }
}
