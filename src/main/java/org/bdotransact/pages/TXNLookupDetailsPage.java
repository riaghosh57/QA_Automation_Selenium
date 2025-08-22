package org.bdotransact.pages;

import com.aventstack.extentreports.ExtentTest;
import org.bdotransact.utils.DBUtil;
import org.bdotransact.utils.ExcelReader;
import org.openqa.selenium.*;

import java.io.IOException;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class TXNLookupDetailsPage {

    private final WebDriver driver;

    // Locators
    private final By messageTypeTextField = By.xpath("//div[normalize-space()='Message Type']/following-sibling::div//div");
    private final By posEntryModeTextField = By.xpath("//div[normalize-space()='POS Entry Mode']/following-sibling::div//div");
    private final By posDataTextField = By.xpath("//div[normalize-space()='POS Data']/following-sibling::div//div");
    private final By posConditionCodeTextField = By.xpath("//div[normalize-space()='POS Condition Code']/following-sibling::div//div");
    private final By posHeading = By.xpath("//h2[text()='Point Of Sale (POS)']");
    private final By backButton = By.linkText("Back");
    private final By responseCodeTextField = By.xpath("//div[normalize-space()='Response Code']/following-sibling::div//div");
    private final By actionCodeTextField = By.xpath("//div[normalize-space()='Action Code']/following-sibling::div//div");
    private final By accountFundingSourceTextField = By.xpath("//div[normalize-space()='Account Funding Source(DE111 DS56 TG80)']/following-sibling::div//div");
    private final By primaryAccountNumberTextField = By.xpath("//div[normalize-space()='Primary Account Number(DE2)']/following-sibling::div//div");
    private final By authIDResponseTextField = By.xpath("//div[normalize-space()='Auth ID Response(DE38)']/following-sibling::div//div");
    private final By cashbackAmountTextField = By.xpath("//div[normalize-space()='Cashback Amount(DE61.1)']/following-sibling::div//div");
    private final By ECITextField = By.xpath("//div[normalize-space()='ECI(DE60.8)']/following-sibling::div//div");
    private final By mccCodeTextField = By.xpath("//div[normalize-space()='Merchant Category code(DE18)']/following-sibling::div//div");
    private final By posEnvrnmntTextField = By.xpath("//div[normalize-space()='POS Envrnmt Field(DE126.13)']/following-sibling::div//div");
    private final By productCodeTextField = By.xpath("//div[normalize-space()='Product ID(DE62.23)']/following-sibling::div//div");
    private final By spendQualfnIndcrTextField = By.xpath("//div[normalize-space()='Spend Qualfn Indcr(DE62.25)']/following-sibling::div//div");
    private final By txnIdentifierTextField = By.xpath("//div[normalize-space()='Transaction Identifier(DE62.2)']/following-sibling::div//div");
    private final By appIDAuthCharIndcrTextField = By.xpath("//div[normalize-space()='AppId Auth Char Indcr(DE62.1)']/following-sibling::div//div");
    private final By cardHolderIDMethodTextField = By.xpath("//div[normalize-space()='Card Holder ID Method(DE111 DS56 TG85)']/following-sibling::div//div");
    private final By currencyCodeTextField = By.xpath("//div[normalize-space()='Currency Code(DE49)']/following-sibling::div//div");
    private final By mrktSpecificAuthDataIndcrTextField = By.xpath("//div[normalize-space()='Market Specific Auth Data Indcr(DE62.4)']/following-sibling::div//div");
    private final By visaPOSEntryModeTextField = By.xpath("//div[normalize-space()='POS Entry Mode(DE22)']/following-sibling::div//div");
    private final By visaResponseCodeTextField = By.xpath("//div[normalize-space()='Response Code(DE39)']/following-sibling::div//div");
    private final By txnAmountTextField = By.xpath("//div[normalize-space()='Transaction Amount(DE4)']/following-sibling::div//div");
    private final By validationCodeTextField = By.xpath("//div[normalize-space()='Validation Code(DE62.3)']/following-sibling::div//div");

    private static final String EXCEL_PATH = "src/test/resources/Txn Details Expected Values.xlsx";

    public TXNLookupDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    // WebElement Getters
    private WebElement getMessageTypeValue() { return driver.findElement(messageTypeTextField); }
    private WebElement getPosConditionCodeValue() { return driver.findElement(posConditionCodeTextField); }
    private WebElement getPosDataValue() { return driver.findElement(posDataTextField); }
    private WebElement getResponseCodeValue() { return driver.findElement(responseCodeTextField); }
    private WebElement getActionCodeValue() { return driver.findElement(actionCodeTextField); }
    private WebElement getPosEntryModeValue() { return driver.findElement(posEntryModeTextField); }
    public WebElement getPrimaryAccountNumberValue() { return driver.findElement(primaryAccountNumberTextField); }
    public WebElement getAccountFundingSourceValue() { return driver.findElement(accountFundingSourceTextField); }
    public WebElement getAuthIDResponseValue() { return driver.findElement(authIDResponseTextField); }
    public WebElement getCashbackAmountValue() { return driver.findElement(cashbackAmountTextField); }
    public WebElement getECIValue() { return driver.findElement(ECITextField); }
    public WebElement getMccCodeValue() { return driver.findElement(mccCodeTextField); }
    public WebElement getPosEnvrnmntValue() { return driver.findElement(posEnvrnmntTextField); }
    public WebElement getProductCodeValue() { return driver.findElement(productCodeTextField); }
    public WebElement getSpendQualfnIndcrValue() { return driver.findElement(spendQualfnIndcrTextField); }
    public WebElement getTxnIdentifierValue() { return driver.findElement(txnIdentifierTextField); }
    public WebElement getAppIDAuthCharIndcrValue() { return driver.findElement(appIDAuthCharIndcrTextField); }
    public WebElement getCardHolderIDMethodValue() { return driver.findElement(cardHolderIDMethodTextField); }
    public WebElement getCurrencyCodeValue() { return driver.findElement(currencyCodeTextField); }
    public WebElement getMrktSpecificAuthDataIndcrValue() { return driver.findElement(mrktSpecificAuthDataIndcrTextField); }
    public WebElement getVisaPOSEntryModeValue() { return driver.findElement(visaPOSEntryModeTextField); }
    public WebElement getVisaResponseCodeValue() { return driver.findElement(visaResponseCodeTextField); }
    public WebElement getTxnAmountValue() { return driver.findElement(txnAmountTextField); }
    public WebElement getValidationCodeValue() { return driver.findElement(validationCodeTextField); }

    // Helpers
    private String getText(WebElement element) {
        return element != null ? element.getText() : "";
    }

    private void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    private String getCardBrandFromCardNumber(String cardNumber) {
        if (cardNumber == null) return "Unknown";
        return switch (cardNumber) {
            case String s when s.startsWith("4") -> "Visa";
            case String s when s.startsWith("5") -> "MasterCard";
            case String s when s.startsWith("6") -> "UPI";
            case String s when s.startsWith("37") -> "Amex";
            case String s when s.startsWith("36") -> "DCI";
            case String s when s.startsWith("35") -> "JCB";
            default -> "Unknown";
        };
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber.length() < 10) throw new IllegalArgumentException("Card number too short to mask");
        String start = cardNumber.substring(0, 6);
        String end = cardNumber.substring(cardNumber.length() - 4);
        return start + "X".repeat(cardNumber.length() - 10) + end;
    }


    public String convertDbAmountToDecimal(String dbAmountRaw) {
        if (dbAmountRaw == null) return null;
        dbAmountRaw = dbAmountRaw.replaceFirst("^0+(?!$)", "");
        int length = dbAmountRaw.length();
        if (length < 3) throw new IllegalArgumentException("Invalid DB amount: " + dbAmountRaw);
        String integerPart = dbAmountRaw.substring(0, length - 2);
        String decimalPart = dbAmountRaw.substring(length - 2);
        return String.format("%.2f", Double.parseDouble(integerPart + "." + decimalPart));
    }

    // DB Interaction
    private Map<String, String> getTransactionDetails(String transactionId) {
        Map<String, String> details = new HashMap<>();
        try (Connection conn = DBUtil.getConnection()) {
            String query = "SELECT * FROM TLF01 WHERE TRANSACTION_ID = ?";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setString(1, transactionId);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        details.put("Primary Account Number", rs.getString("CARD_NUM"));
                        details.put("Card Holder ID Method", rs.getString("KEK"));
                        details.put("Validation Code", rs.getString("VISA_VALIDATION_CODE"));
                        details.put("Transaction Amount", rs.getString("TOTAL_AMOUNT"));
                        details.put("Market Specific Auth Data Indcr", rs.getString("PRODUCT16_QUANTITY"));
                        details.put("ECI", rs.getString("PROFILE"));
                        details.put("Currency Code", rs.getString("CURRENCY_CODE"));
                        details.put("Transaction Identifier", rs.getString("VISA_TRAN_ID"));
                        details.put("Spend Qualfn Indcr", rs.getString("PRODUCT8_CODE"));
                        details.put("POS Entry Mode", rs.getString("POS_ENTRY_MODE"));
                        details.put("Product ID", rs.getString("PRODUCT8_CODE"));
                        details.put("POS Envrnmt Field", rs.getString("PRODUCT8_QUANTITY"));
                        details.put("Response Code", rs.getString("AUTH_NUMBER"));
                        details.put("Merchant Category Code", rs.getString("CATEGORY_CODE"));
                        details.put("Auth ID Response", rs.getString("AUTH_NUMBER"));
                        details.put("Account Funding Source", rs.getString("KEK"));
                        details.put("Appid Auth Char Indcr", rs.getString("VISA_CHAR_INDICATOR"));
                        details.put("Cashback Amount", rs.getString("ADD_AMOUNTS"));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeConnection();
        }
        return details;
    }

    // Business Logic / Validation
    //POS Data check
    public boolean checkPOSData(String cardNumber, ExtentTest extentTest) throws IOException {
        String messageType = getText(getMessageTypeValue()).trim();
        String posConditionCode = getText(getPosConditionCodeValue()).split("\\|")[0].trim();
        String posEntryMode = getText(getPosEntryModeValue()).split("\\|")[0].trim();
        String posData = getText(getPosDataValue()).trim();

        scrollToElement(driver.findElement(posHeading));

        String brand = getCardBrandFromCardNumber(cardNumber);
        ExcelReader reader = new ExcelReader(EXCEL_PATH, "Scheme Auth POS Data");
        String expectedPOSData = reader.getPOSDataForBrand(messageType, posEntryMode, posConditionCode, brand);

        logPosInfo(extentTest, brand, messageType, posConditionCode, posEntryMode, posData);

        if (expectedPOSData == null) {
            extentTest.info("<span style='color:orange;'>⚠️ No matching data in Excel for the provided input.</span>");
            return false;
        }

        if (expectedPOSData.equals(posData)) {
            extentTest.info("✅ POS Data Matches for <b>" + brand + "</b>");
            return true;
        } else {
            extentTest.info("🔍 POS Data mismatch for: <b>" + brand + "</b>");
            extentTest.info("🔍 Expected POS Data: <span style='color:green;'>" + expectedPOSData + "</span>");
            extentTest.info("📌 Actual POS Data: <span style='color:red;'>" + posData + "</span>");
            return false;
        }
    }
    //Action Code Check
    public boolean checkActionCode(String cardNumber, ExtentTest extentTest) throws IOException {
        ExcelReader reader = new ExcelReader(EXCEL_PATH, "Action Code");
        Map<String, String> expectedMap = reader.loadResponseActionCodeMap("Response Code", "Action Code");

        String brand = getCardBrandFromCardNumber(cardNumber);
        String responseCode = getText(getResponseCodeValue()).trim();
        String actualActionCode = getText(getActionCodeValue()).trim();

        String expectedActionCode = expectedMap.get(responseCode);

        extentTest.info("Card Brand  : " + brand);

        if (expectedActionCode == null) {
            extentTest.info("Unexpected Response Code: <span style='color:orange;'>" + responseCode + "</span>");
            return false;
        }

        if (expectedActionCode.equals(actualActionCode)) {
            extentTest.info(" Response Code: <span style='color:green;'>" + responseCode + "</span>");
            extentTest.info(" Action Code: <span style='color:green;'>" + actualActionCode + "</span>");
            return true;
        } else {
            extentTest.info("🔍 Expected Action Code: <span style='color:green;'>" + expectedActionCode + "</span>");
            extentTest.info("📌 Actual Action Code: <span style='color:red;'>" + actualActionCode + "</span>");
            return false;
        }
    }


    public boolean getAccountFundingSourceDetails(String txnNumber, String cardNumber, ExtentTest extentTest) {
        Map<String, String> txnDetails = getTransactionDetails(txnNumber);
        String actualAccountFundingSource = getText(getAccountFundingSourceValue()).trim();
        String expectedAccountFundingSource = txnDetails.get("Account Funding Source").trim();
        System.out.println("expectedAccountFundingSource" + expectedAccountFundingSource);

        if (expectedAccountFundingSource.equals(actualAccountFundingSource)) {
            extentTest.info(
                    "Account Funding Source(DE111 DS56 TG80) Value Matched: Value is <span style='color:green;'><b>"
                            + actualAccountFundingSource +
                            "</b></span>"
            );
            extentTest.info("Card Number: " + cardNumber);
            extentTest.info("Transaction Number: " + txnNumber);
            return true;
        } else {
            extentTest.info("Account Funding Source(DE111 DS56 TG80) Mismatched <br>" +
                    "Expected: <b style='color:green;'>" + expectedAccountFundingSource + "</b><br>" +
                    "Actual: <b style='color:red;'>" + actualAccountFundingSource + "</b>");
            extentTest.info("Card Number: " + cardNumber);
            extentTest.info("Transaction Number: " + txnNumber);
            return false;
        }
    }

    public boolean verifyVISATransactionAmount(String txnNumber){
        Map<String, String> txnDetails = getTransactionDetails(txnNumber);

        String visaTxnAmountRaw = txnDetails.get("Transaction Amount");
        String visaTxnAmountActual = getText(getTxnAmountValue()).trim();
        String visaTxnAmountExpected = convertDbAmountToDecimal(visaTxnAmountRaw);
        if (visaTxnAmountExpected.equals(visaTxnAmountActual)) {

            return true;
        } else {

            return false;
        }

    }

    public boolean verifyVISACashbackAmount(String txnNumber){
        Map<String, String> txnDetails = getTransactionDetails(txnNumber);

        String visaCashAmountRaw = txnDetails.get("Cashback Amount");
        String visaCashbackAmountActual = getText(getCashbackAmountValue()).trim();
        String visaCashbackAmountExpected = convertDbAmountToDecimal(visaCashAmountRaw);
        if (visaCashbackAmountExpected.equals(visaCashbackAmountActual)) {

            return true;
        } else {

            return false;
        }

    }

    public Map<String, String> getVisaTransactionAmounts(String txnNumber) {
        Map<String, String> txnDetails = getTransactionDetails(txnNumber);

        String visaTxnAmountRaw = txnDetails.get("Transaction Amount");
        String visaTxnAmountActual = getText(getTxnAmountValue()).trim();
        String visaTxnAmountExpected = convertDbAmountToDecimal(visaTxnAmountRaw);

        Map<String, String> result = new HashMap<>();
        result.put("actual", visaTxnAmountActual);
        result.put("expected", visaTxnAmountExpected);

        return result;
    }
    public Map<String, String> getVisaCashbackAmounts(String txnNumber) {
        Map<String, String> txnDetails = getTransactionDetails(txnNumber);

        String visaCashbackAmountRaw = txnDetails.get("Cashback Amount");
        String visaCashbackAmountActual = getText(getCashbackAmountValue()).trim();
        String visaCashbackAmountExpected = convertDbAmountToDecimal(visaCashbackAmountRaw);

        Map<String, String> result = new HashMap<>();
        result.put("actual", visaCashbackAmountActual);
        result.put("expected", visaCashbackAmountExpected);

        return result;
    }

    public Map<String, String> getPrimaryAccountNumberDetails(String txnNumber) {
        Map<String, String> txnDetails = getTransactionDetails(txnNumber);
        String pan = txnDetails.get("Primary Account Number");
        String maskedCard = getText(getPrimaryAccountNumberValue()).trim();
        String expectedMasked = maskCardNumber(pan);

        Map<String, String> result = new HashMap<>();
        result.put("maskedCard", maskedCard);
        result.put("maskedExpected", expectedMasked);
        result.put("primaryAccountNumber", pan);
        return result;
    }

    public boolean verifyAmountField(String txnNumber, String dbFieldName, Supplier<String> uiValueSupplier) {
        Map<String, String> txnDetails = getTransactionDetails(txnNumber);

        String dbAmountRaw = txnDetails.get(dbFieldName);
        String uiAmountActual = uiValueSupplier.get().trim();
        String dbAmountExpected = convertDbAmountToDecimal(dbAmountRaw);

        if (!dbAmountExpected.equals(uiAmountActual)) {
            System.out.println("Mismatch in " + dbFieldName + ": Expected = " + dbAmountExpected + ", Actual = " + uiAmountActual);
        }

        return dbAmountExpected.equals(uiAmountActual);
    }

    public boolean verifyEDQPField(String txnNumber, String cardNumber, ExtentTest extentTest,
                                   String fieldKey, Supplier<WebElement> valueLocator) {

        Map<String, String> txnDetails = getTransactionDetails(txnNumber);

        String actualValue = valueLocator.get() != null && getText(valueLocator.get()) != null
                ? getText(valueLocator.get()).trim()
                : "";

        String expectedValue = txnDetails.get(fieldKey) != null
                ? txnDetails.get(fieldKey).trim()
                : "";

        if (expectedValue.equals(actualValue)) {
            extentTest.info(fieldKey + " Value Matched: <span style='color:green;'><b>"
                    + actualValue + "</b></span>");
            extentTest.info("Card Number: " + cardNumber);
            extentTest.info("Transaction Number: " + txnNumber);
            return true;
        } else {
            extentTest.info(fieldKey + " Mismatched <br>" +
                    "Expected: <b style='color:green;'>" + expectedValue + "</b><br>" +
                    "Actual: <b style='color:red;'>" + actualValue + "</b>");
            extentTest.info("Card Number: " + cardNumber);
            extentTest.info("Transaction Number: " + txnNumber);
            return false;
        }
    }

    private void logPosInfo(ExtentTest extentTest, String brand, String msgType, String condCode, String entryMode, String posData) {
        extentTest.info("Card Brand  : " + brand);
        extentTest.info("Message Type on UI       : " + msgType);
        extentTest.info("POS Condition Code on UI : " + condCode);
        extentTest.info("POS Entry Mode on UI     : " + entryMode);
        extentTest.info("POS Data Captured on UI  : " + posData);
    }
}
