package org.bdotransact.pages;

import com.aventstack.extentreports.ExtentTest;
import org.bdotransact.utils.ExcelReader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.IOException;

public class TXNLookupDetailsPage {

    private WebDriver driver;

    private final By messageTypeTextField = By.xpath("//div[normalize-space()='Message Type']/following-sibling::div//div");
    private final By posEntryModeTextField = By.xpath("//div[normalize-space()='POS Entry Mode']/following-sibling::div//div");
    private final By posDataTextField = By.xpath("//div[normalize-space()='POS Data']/following-sibling::div//div");
    private final By posConditionCodeTextField = By.xpath("//div[normalize-space()='POS Condition Code']/following-sibling::div//div");
    private final By POSHeading = By.xpath("//h2[text()='Point Of Sale (POS)']");
    private final By BackButton = By.linkText("Back");


    public TXNLookupDetailsPage(WebDriver driver) {
        this.driver = driver;
    }


    public boolean checkPOSData(String cardNumber, ExtentTest extentTest) throws IOException {
        String messageTypeText = getText(getMessageTypeValue()).trim();
        String posConditionCodeText = getText(getPosConditionCodeValue()).split("\\|")[0].trim();
        String posEntryModeText = getText(getPosEntryModeValue()).split("\\|")[0].trim();
        String posDataText = getText(getPosDataValue()).trim();

        WebElement element = driver.findElement(POSHeading);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

        System.out.println("Message Type       : " + messageTypeText);
        System.out.println("POS Condition Code : " + posConditionCodeText);
        System.out.println("POS Entry Mode     : " + posEntryModeText);
        System.out.println("POS Data Captured  : " + posDataText);


        String brand = getCardBrandFromCardNumber(cardNumber);
        System.out.println("🔍 Detected Card Brand: " + brand);
        ExcelReader reader = new ExcelReader("src/test/resources/Auths and POS Reference Values.xlsx", "Scheme Auth POS Data"); // TODO: Externalize path
        String expectedPOSData = reader.getPOSDataForBrand(messageTypeText, posEntryModeText, posConditionCodeText, brand);


        if (expectedPOSData == null) {
            System.out.println("⚠️ No matching data in Excel for the provided input." + " " + brand);
            extentTest.info("Card Brand  : " + brand);
            extentTest.info("Message Type on UI       : " + messageTypeText);
            extentTest.info("POS Condition Code on UI : " + posConditionCodeText);
            extentTest.info("POS Entry Mode on UI     : " + posEntryModeText);
            extentTest.info("POS Data Captured on UI  : " + posDataText);
            extentTest.info("<span style='color:orange;'>⚠️ No matching data in Excel for the provided input.</span>");
            return false;

        } else if (expectedPOSData.equals(posDataText)) {
            System.out.println("✅ POS Data matches for " + brand);
            extentTest.info("✅ POS Data Matches for <b>" + brand + "</b>");
            return true;

        } else {
            System.out.println("❌ POS Data mismatch for " + brand);
            System.out.println("Expected: " + expectedPOSData);
            System.out.println("Actual  : " + posDataText);
            extentTest.info("🔍 POS Data mismatch for: <b>" + brand + "</b>");
            extentTest.info("🔍 Expected POS Data: <span style='color:green;'>" + expectedPOSData + "</span>");
            extentTest.info("📌 Actual POS Data: <span style='color:red;'>" + posDataText + "</span>");
            return false;
        }


    }

    private String getCardBrandFromCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 2) return "Unknown";

        if (cardNumber.startsWith("4")) return "Visa";
        if (cardNumber.startsWith("5")) return "MasterCard";
        if (cardNumber.startsWith("6")) return "UPI";
        if (cardNumber.startsWith("37")) return "Amex";
        if (cardNumber.startsWith("36")) return "DCI";
        if (cardNumber.startsWith("35")) return "JCB";

        return "Unknown";
    }
    public void navigateToTxnSearchPage() throws InterruptedException {
        driver.findElement(BackButton).click();
        Thread.sleep(5000);

    }
    private WebElement getMessageTypeValue() {
        return driver.findElement(messageTypeTextField);
    }

    private WebElement getPosConditionCodeValue() {
        return driver.findElement(posConditionCodeTextField);
    }

    private WebElement getPosDataValue() {
        return driver.findElement(posDataTextField);
    }

    private WebElement getPosEntryModeValue() {
        return driver.findElement(posEntryModeTextField);
    }

    private String getText(WebElement element) {
        return element != null ? element.getText() : "";
    }

}

