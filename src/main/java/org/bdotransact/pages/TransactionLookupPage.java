package org.bdotransact.pages;

import org.bdotransact.utils.WaitUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TransactionLookupPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By menuButton = By.xpath("//nav//ul/li[9]//button/span");
    private final By submenuButton = By.xpath("//div[@role='menu']//div[contains(@class,'v-list-item')]");

    private final By posEFTRadioBtn = By.xpath("//label[normalize-space()='Search POS/EFT Transactions']");
    private final By stipRadioBtn = By.xpath("//label[normalize-space()='Search TLF01_STIP Transactions']");

    private final By cardNumberTextField = By.id("card_number");
    private final By startDateInput = By.xpath("(//input[@placeholder='dd/mm/yyyy'])[1]");
    private final By endDateInput = By.xpath("(//input[@placeholder='dd/mm/yyyy'])[2]");

    private final By searchButton = By.xpath("//span[normalize-space()='Search']");
    private final By rowsPerPageContainer = By.xpath("//div[contains(@class, 'v-select__selections')]");
    private final By option50 = By.xpath("//div[@role='option' and normalize-space()='50']");

    public TransactionLookupPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By getTxnViewLink(String txnNumber) {
        return By.xpath("//td[contains(text(), '" + txnNumber + "')]/parent::tr//a[text()='View']");
    }

    public void navigateToTxnLookupPage() {
        //click on Transaction Tab
        WaitUtil.waitAndClick(driver, menuButton);
        //Click on Transaction look up
        WaitUtil.waitAndClick(driver, submenuButton);
        WaitUtil.waitShort();
    }

    public void searchForTxn(String startDate, String endDate, String cardNumber) {
        //enter the txn start date
        setInputUsingJS(driver.findElement(startDateInput), startDate);
        //enter the txn end date
        setInputUsingJS(driver.findElement(endDateInput), endDate);
        //enter the card number
        setInputUsingJS(driver.findElement(cardNumberTextField), cardNumber);
        //click on the search button
        driver.findElement(searchButton).click();
        WaitUtil.waitShort();
    }

    public void navigateToTxnDetailsPage(String txnNumber) {
        By txnViewLink = getTxnViewLink(txnNumber);

        // Step 1: Try to locate the txnViewLink on the current page
        if (isElementPresent(txnViewLink)) {
            scrollAndClick(txnViewLink);
        } else {
            // Step 2: If not found, increase rows per page to 50 and try again
            wait.until(ExpectedConditions.elementToBeClickable(rowsPerPageContainer)).click();
            wait.until(ExpectedConditions.elementToBeClickable(option50)).click();
            WaitUtil.waitShort(); // wait for table to reload

            // Step 3: Try again after increasing rows
            if (isElementPresent(txnViewLink)) {
                scrollAndClick(txnViewLink);
            } else {
                throw new NoSuchElementException("Transaction with number " + txnNumber + " not found even after expanding rows.");
            }
        }
    }


    private void setInputUsingJS(WebElement element, String value) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value=arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
                element, value
        );
    }

    private boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    private void scrollAndClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        WaitUtil.waitShort();
        WaitUtil.waitAndClick(driver, locator);
        WaitUtil.waitShort();
    }
}
