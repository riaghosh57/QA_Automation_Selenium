package org.bdotransact.test;

import org.bdotransact.pages.LoginPage;
import org.bdotransact.pages.BrowserWarningPage;
import org.bdotransact.utils.DBUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class LoginTest extends BaseTest {

    private final String URL = "https://keycloak-atpgen3.apps.atpgen3.tfstaging.com/realms/BDO/protocol/openid-connect/auth?client_id=bdotransact&redirect_uri=https%3A%2F%2Fuser-interface-atpgen3.apps.atpgen3.tfstaging.com%2F&state=1ba89450-6311-4548-8b7f-51b6c3aaf71c&response_mode=fragment&response_type=code&scope=openid&nonce=0b438f3d-bd37-47ce-9e76-c7ea236dc9c6&code_challenge=YFBeLQV1QkTVt1JJ8YiEZRhizO5p-zlSGWZqt6wHZoA&code_challenge_method=S256";
    private final String USERNAME = "jayakumar12";
    private final String PASSWORD = "test123456";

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

        String expectedTitle = "BDO Transact";

        //verify if application is landed in the home page by comparing page title
        Assert.assertEquals(actualTitle, expectedTitle, "Page title after login does not match!");



    }
}
