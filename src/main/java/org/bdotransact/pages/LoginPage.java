package org.bdotransact.pages;

import org.bdotransact.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    private final By detailsButton = By.id("details-button");
    private final By proceedLink = By.id("proceed-link");
    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton = By.name("login");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open(String url) {
        driver.get(url);
    }

    public void handleBrowserWarning() {
        WaitUtil.waitAndClick(driver, detailsButton);
        WaitUtil.waitAndClick(driver, proceedLink);
    }

    public void login(String username, String password) {
        WaitUtil.waitForVisibility(driver, usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }

}
