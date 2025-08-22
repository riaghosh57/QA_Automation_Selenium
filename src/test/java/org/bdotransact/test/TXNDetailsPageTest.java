package org.bdotransact.test;

import com.aventstack.extentreports.ExtentTest;
import org.bdotransact.pages.TXNLookupDetailsPage;
import org.bdotransact.pages.TransactionLookupPage;
import org.bdotransact.utils.ExcelReader;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.*;

import java.io.IOException;
import java.util.Map;
import java.util.function.Supplier;

public class TXNDetailsPageTest extends BaseTest {

    private TransactionLookupPage transactionLookupPage;
    private TXNLookupDetailsPage txnLookupDetailsPage;

    @BeforeClass
    public void initPageObjects() {
        transactionLookupPage = new TransactionLookupPage(driver);
        txnLookupDetailsPage = new TXNLookupDetailsPage(driver);
    }

    // ------------------ POS VALIDATION ------------------
    @Test(dependsOnMethods = "testLogin", dataProvider = "posTestData", priority = 1)
    public void verifyPOS(String brand, String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        Reporter.log("📝 Running POS Test: " + brand + " | " + description, true);
        searchAndNavigateToTxnDetails(startDate, endDate, cardNumber, txnNumber);

        ExtentTest extentTest = extent.createTest("POS Validation - " + brand + " - " + description);
        runValidation("POS Data", () -> {
            try {
                return txnLookupDetailsPage.checkPOSData(cardNumber, extentTest);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }, extentTest, cardNumber, description);
    }

    // ------------------ ACTION CODE VALIDATION ------------------
    @Test(dependsOnMethods = "testLogin", dataProvider = "actionCodeData", priority = 2)
    public void verifyActionCode(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        searchAndNavigateToTxnDetails(startDate, endDate, cardNumber, txnNumber);

        ExtentTest extentTest = extent.createTest("Action Code Validation - " + description);
        runValidation("Action Code", () -> {
            try {
                return txnLookupDetailsPage.checkActionCode(cardNumber, extentTest);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }, extentTest, cardNumber, description);
    }

    // ------------------ EDQP VALIDATION ------------------
    @Test(dependsOnMethods = "testLogin", dataProvider = "edqpData", priority = 3)
    public void verifyEDQPValues(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        searchAndNavigateToTxnDetails(startDate, endDate, cardNumber, txnNumber);

        verifyEDQPPAN(cardNumber, txnNumber, description);
        verifyVisaEDQPField("Account Funding Source",
                () -> txnLookupDetailsPage.getAccountFundingSourceValue(),
                cardNumber, txnNumber, description);
        verifyVisaEDQPField("Auth ID Response",
                () -> txnLookupDetailsPage.getAuthIDResponseValue(),
                cardNumber, txnNumber, description);
        verifyVisaEDQPField("Card Holder ID Method",
                () -> txnLookupDetailsPage.getCardHolderIDMethodValue(),
                cardNumber, txnNumber, description);
        verifyVisaEDQPField("Validation Code",
                () -> txnLookupDetailsPage.getValidationCodeValue(),
                cardNumber, txnNumber, description);

        verifyEDQPTxnAmount(txnNumber, cardNumber, description);
        verifyVisaEDQPField("Market Specific Auth Data Indcr",
                () -> txnLookupDetailsPage.getMrktSpecificAuthDataIndcrValue(),
                cardNumber, txnNumber, description);
        verifyVisaEDQPField("ECI",
                () -> txnLookupDetailsPage.getECIValue(),
                cardNumber, txnNumber, description);
        verifyVisaEDQPField("Currency Code",
                () -> txnLookupDetailsPage.getCurrencyCodeValue(),
                cardNumber, txnNumber, description);
        verifyVisaEDQPField("Transaction Identifier",
                () -> txnLookupDetailsPage.getTxnIdentifierValue(),
                cardNumber, txnNumber, description);
        verifyVisaEDQPField("Spend Qualfn Indcr",
                () -> txnLookupDetailsPage.getSpendQualfnIndcrValue(),
                cardNumber, txnNumber, description);
        verifyVisaEDQPField("POS Entry Mode",
                () -> txnLookupDetailsPage.getVisaPOSEntryModeValue(),
                cardNumber, txnNumber, description);
        verifyVisaEDQPField("Product ID",
                () -> txnLookupDetailsPage.getProductCodeValue(),
                cardNumber, txnNumber, description);
        verifyVisaEDQPField("POS Envrnmt Field",
                () -> txnLookupDetailsPage.getPosEnvrnmntValue(),
                cardNumber, txnNumber, description);
        verifyVisaEDQPField("Response Code",
                () -> txnLookupDetailsPage.getVisaResponseCodeValue(),
                cardNumber, txnNumber, description);
        verifyVisaEDQPField("Merchant Category Code",
                () -> txnLookupDetailsPage.getMccCodeValue(),
                cardNumber, txnNumber, description);
        verifyVisaEDQPField("Appid Auth Char Indcr",
                () -> txnLookupDetailsPage.getAppIDAuthCharIndcrValue(),
                cardNumber, txnNumber, description);
        verifyEDQPCashbackAmount(txnNumber, cardNumber, description);


    }

    private void verifyEDQPPAN(String cardNumber, String txnNumber, String description) {
        Map<String, String> panDetails = txnLookupDetailsPage.getPrimaryAccountNumberDetails(txnNumber);
        String maskedCard = panDetails.get("maskedCard");
        String maskedExpected = panDetails.get("maskedExpected");

        ExtentTest extentTest = extent.createTest("PAN Validation - " + description);
        try {
            Assert.assertEquals(maskedCard, maskedExpected, "Masked PAN does not match");
            extentTest.pass("✅ Primary Account Number(DE2) Matched, value is: " + maskedCard);
        } catch (AssertionError e) {
            extentTest.fail("❌ Primary Account Number(DE2) Mismatched <br>" +
                    "Expected: <b style='color:green;'>" + maskedExpected + "</b><br>" +
                    "Actual: <b style='color:red;'>" + maskedCard + "</b>");
            throw e;
        } finally {
            extentTest.info("Card Number: " + cardNumber);
            extentTest.info("Transaction Number: " + txnNumber);
        }
    }

    private void verifyEDQPTxnAmount(String txnNumber, String cardNumber, String description) {
        Map<String, String> amounts = txnLookupDetailsPage.getVisaTransactionAmounts(txnNumber);

        boolean isTxnAmountCorrect = txnLookupDetailsPage.verifyAmountField(
                txnNumber,
                "Transaction Amount",
                () -> txnLookupDetailsPage.getTxnAmountValue().getText()
        );

        String actual = amounts.get("actual");
        String expected = amounts.get("expected");

        ExtentTest extentTest = extent.createTest("Transaction Amount(DE4) Validation - " + description);

        if (!isTxnAmountCorrect) {
            extentTest.fail("❌ Transaction Amount(DE4) Mismatched <br>" +
                    "Expected: <b style='color:green;'>" + expected + "</b><br>" +
                    "Actual: <b style='color:red;'>" + actual + "</b>");
            extentTest.info("Card Number: " + cardNumber);
            extentTest.info("Transaction Number: " + txnNumber);
        } else {
            extentTest.pass("✅ Transaction Amount(DE4) Matched , Value is: " + actual);
            extentTest.info("Card Number: " + cardNumber);
            extentTest.info("Transaction Number: " + txnNumber);
        }
    }

    private void verifyEDQPCashbackAmount(String txnNumber, String cardNumber, String description) {
        Map<String, String> amounts = txnLookupDetailsPage.getVisaCashbackAmounts(txnNumber);

        boolean isCashbackCorrect = txnLookupDetailsPage.verifyAmountField(
                txnNumber,
                "Cashback Amount",
                () -> txnLookupDetailsPage.getCashbackAmountValue().getText()
        );

        String actual = amounts.get("actual");
        String expected = amounts.get("expected");

        ExtentTest extentTest = extent.createTest("Cashback Amount(DE61.1) Validation - " + description);

        if (!isCashbackCorrect) {
            extentTest.fail("❌ Cashback Amount(DE61.1) Mismatched <br>" +
                    "Expected: <b style='color:green;'>" + expected + "</b><br>" +
                    "Actual: <b style='color:red;'>" + actual + "</b>");
            extentTest.info("Card Number: " + cardNumber);
            extentTest.info("Transaction Number: " + txnNumber);
        } else {
            extentTest.pass("✅ Cashback Amount(DE61.1) Matched , Value is: " + actual);
            extentTest.info("Card Number: " + cardNumber);
            extentTest.info("Transaction Number: " + txnNumber);
        }
    }

    // ------------------ GENERIC VALIDATION METHOD ------------------
    private void runValidation(String validationName, Supplier<Boolean> validationLogic, ExtentTest extentTest, String cardNumber, String description) {
        boolean result = validationLogic.get();
        if (!result) {
            extentTest.fail("❌ " + validationName + " Mismatch for Card: <b>" + cardNumber + "</b> " + description);
        } else {
            extentTest.pass("✅ " + validationName + " Matched for Card: " + cardNumber + description);
        }
    }
    // ------------------ GENERIC VALIDATION METHOD FOR VISA EDQP ------------------

    private void verifyVisaEDQPField(String fieldName, Supplier<WebElement> locatorSupplier,
                                     String cardNumber, String txnNumber, String description) {

        ExtentTest extentTest = extent.createTest(fieldName + " - " + description);

        runValidation(fieldName,
                () -> txnLookupDetailsPage.verifyEDQPField(txnNumber, cardNumber, extentTest, fieldName, locatorSupplier),
                extentTest, cardNumber, "");
    }

    // ------------------ UTILITIES ------------------
    private void searchAndNavigateToTxnDetails(String startDate, String endDate, String cardNumber, String txnNumber) {
        transactionLookupPage.navigateToTxnLookupPage();
        transactionLookupPage.searchForTxn(startDate, endDate, cardNumber);
        transactionLookupPage.navigateToTxnDetailsPage(txnNumber);
    }

    private Object[][] loadExcelData(String filePath) throws IOException {
        ExcelReader reader = new ExcelReader(filePath, "SearchInputs");
        return reader.getAllRowsAsDataProvider(1, 5);
    }

    // ------------------ DATA PROVIDERS ------------------
    @DataProvider(name = "posTestData")
    public Object[][] posTestData() throws IOException {
        return mergeDataFromMultipleFiles(new String[][]{
                {"Visa", "src/test/resources/Sample_Visa_Copy.xlsx"},
                {"MasterCard", "src/test/resources/POSTestData_MC.xlsx"},
                {"Amex", "src/test/resources/POSTestData_Amex.xlsx"},
                {"Diners", "src/test/resources/POSTestData_Dinners.xlsx"},
                {"JCB", "src/test/resources/POSTestData_JCB.xlsx"},
                {"UPI", "src/test/resources/POSTestData_UPI.xlsx"}
        });
    }

    @DataProvider(name = "actionCodeData")
    public Object[][] actionCodeData() throws IOException {
        return loadExcelData("src/test/resources/ActionCodeTestData.xlsx");
    }

    @DataProvider(name = "edqpData")
    public Object[][] edqpData() throws IOException {
        return loadExcelData("src/test/resources/Sample_Visa_Copy.xlsx");
    }

    private Object[][] mergeDataFromMultipleFiles(String[][] brandAndPaths) throws IOException {
        // Merge all brands + Excel rows into one data provider
        java.util.List<Object[]> mergedList = new java.util.ArrayList<>();
        for (String[] entry : brandAndPaths) {
            String brand = entry[0];
            String filePath = entry[1];
            Object[][] fileData = loadExcelData(filePath);
            for (Object[] row : fileData) {
                mergedList.add(new Object[]{brand, row[0], row[1], row[2], row[3], row[4]});
            }
        }
        return mergedList.toArray(new Object[0][0]);
    }
}
