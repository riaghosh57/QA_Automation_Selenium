package org.test.test;

import org.test.pages.LoginPage;
import org.test.pages.BrowserWarningPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private final String URL = "";
    private final String USERNAME = "";
    private final String PASSWORD = "";

    @Test
    public void testLogin() {
        setUp("chrome");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(URL);
        loginPage.handleBrowserWarning();
        loginPage.login(USERNAME, PASSWORD);

        BrowserWarningPage handleWarning = new BrowserWarningPage(driver);
        handleWarning.performPostLoginActions();

        String actualTitle = driver.getTitle();
        System.out.println("Page Title: " + actualTitle);

        String expectedTitle = "";

        //verify if application is landed in the home page by comparing page title
        Assert.assertEquals(actualTitle, expectedTitle, "Page title after login does not match!");



    }
}
