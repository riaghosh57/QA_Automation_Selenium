package org.bdotransact.pages;

import org.bdotransact.utils.WaitUtil;
import org.openqa.selenium.*;

public class TransactionLookupPage {
    private final WebDriver driver;

    // Locators
    private final By menuButton = By.xpath("//*[@id=\"app\"]/div[2]/div[1]/div[2]/div[2]/div/nav/ul/li[9]/button/span");
    private final By submenuButton = By.xpath("//*[@id=\"app\"]/div[3]/div/div[1]/div/div");
    private final By posEFTRadioBtn = By.xpath("//label[normalize-space()='Search POS/EFT Transactions']");
    private final By stipRadioBtn = By.xpath("//label[normalize-space()='Search TLF01_STIP Transactions']");
    private final By cardNumberTextField = By.xpath("//div[contains(@class,'v-input') and contains(@class,'v-text-field')]//input[@id='card_number']");
    private final By startDATETextField = By.xpath("(//input[@placeholder='dd/mm/yyyy'])[1]");
    private final By endDATETextField = By.xpath("(//input[@placeholder='dd/mm/yyyy'])[2]");
    private final By searchButton = By.xpath("//span[normalize-space()='Search']");
    private By getTxnViewLink(String txnNumber) {
        return By.xpath("//td[contains(text(), '" + txnNumber + "')]/parent::tr//a[text()='View']");
    }
    public TransactionLookupPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToTxnLookupPage() {
        WaitUtil.waitAndClick(driver, menuButton);
        WaitUtil.waitAndClick(driver, submenuButton);
        sleep(5000);
    }

    public void searchForTxn(String startDate, String endDate, String cardNumber) {
        setInputUsingJS(getStartDateInput(), startDate);
        setInputUsingJS(getEndDateInput(), endDate);
        setInputUsingJS(getCardNumberInput(), cardNumber);
        driver.findElement(searchButton).click();
        sleep(5000);
    }

    public void navigateToTxnDetailsPage(String txnNumber) {
        By txnViewLink = getTxnViewLink(txnNumber);
        WebElement element = driver.findElement(txnViewLink);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        sleep(3000);
        WaitUtil.waitAndClick(driver, txnViewLink);
        sleep(3000);
    }


    private WebElement getStartDateInput() {
        return driver.findElement(startDATETextField);
    }

    private WebElement getEndDateInput() {
        return driver.findElement(endDATETextField);
    }

    private WebElement getCardNumberInput() {
        return driver.findElement(cardNumberTextField);
    }

    private void setInputUsingJS(WebElement element, String value) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value='" + value + "'; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
                element
        );
    }


    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
