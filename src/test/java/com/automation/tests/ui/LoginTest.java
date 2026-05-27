package com.automation.tests.ui;

import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;
import com.automation.utils.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(
            dataProvider = "loginData",
            dataProviderClass = TestDataProvider.class
    )

    public void verifyMultipleUserLogins(
            String username,
            String password,
            boolean shouldLogin
    ) {

        LoginPage loginPage = new LoginPage(page);

        loginPage.login(username, password);

        if (shouldLogin) {

            Assert.assertTrue(
                    page.url().contains("inventory")
            );

        } else {

            Assert.assertTrue(
                    loginPage.getErrorMessage()
                            .contains("Sorry")
            );

        }

    }

}