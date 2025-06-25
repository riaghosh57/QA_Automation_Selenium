package org.bdotransact.pages;


import org.bdotransact.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BrowserWarningPage {
    private WebDriver driver;

    private final By continueButton = By.xpath("//*[@id=\"app\"]/div[3]/div/div/div[3]/button/span");


    public BrowserWarningPage(WebDriver driver) {
        this.driver = driver;
    }

    public void performPostLoginActions() {
        WaitUtil.waitAndClick(driver, continueButton);
        WaitUtil.implicitWait(driver, 15);

    }
}
