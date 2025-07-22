package org.bdotransact.test;

import com.aventstack.extentreports.ExtentTest;
import org.bdotransact.pages.TXNLookupDetailsPage;
import org.bdotransact.pages.TransactionLookupPage;
import org.bdotransact.utils.ExcelReader;
import org.testng.Reporter;
import org.testng.annotations.*;

import java.io.IOException;

public class TXNDetailsPageTest extends BaseTest {

    private TransactionLookupPage transactionLookupPage;
    private TXNLookupDetailsPage txnLookupDetailsPage;

    @BeforeClass
    public void initPageObjects() {
        transactionLookupPage = new TransactionLookupPage(driver);
        txnLookupDetailsPage = new TXNLookupDetailsPage(driver);
    }

    private void runPOSValidationTest(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        Reporter.log("📝 Running test: " + description, true);
        transactionLookupPage.navigateToTxnLookupPage();
        transactionLookupPage.searchForTxn(startDate, endDate, cardNumber);
        transactionLookupPage.navigateToTxnDetailsPage(txnNumber);

        ExtentTest extentTest = extent.createTest("POS Validation - " + description);
        boolean testResult = txnLookupDetailsPage.checkPOSData(cardNumber, extentTest);

        if (!testResult) {
            extentTest.fail("❌ POS Data Mismatch for Card: <b>" + cardNumber + "</b>  Transaction Type: " + description);
        } else {
            extentTest.pass("✅ POS Data Matched for Card: " + cardNumber + "  Transaction Type: " + description);
        }
    }

    @Test(
            dependsOnMethods = "testLogin",
            dataProvider = "txnSearchDataVisa",
            priority = 1,
            description = "Validates POS Data for multiple Visa transactions",
            enabled = true)
    public void verifyVisaPOS(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        runPOSValidationTest(startDate, endDate, cardNumber, txnNumber, description);
    }

    @Test(dataProvider = "txnSearchDataMC", priority = 2, enabled = false)
    public void verifyMasterCardPOS(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        runPOSValidationTest(startDate, endDate, cardNumber, txnNumber, description);
    }

    @Test(dataProvider = "txnSearchDataAmex", priority = 3, enabled = false)
    public void verifyAmexPOS(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        runPOSValidationTest(startDate, endDate, cardNumber, txnNumber, description);
    }

    @Test(dataProvider = "txnSearchDataDinners", priority = 4, enabled = false)
    public void verifyDinersPOS(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        runPOSValidationTest(startDate, endDate, cardNumber, txnNumber, description);
    }

    @Test(dataProvider = "txnSearchDataJCB", priority = 5, enabled = false)
    public void verifyJCBPOS(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        runPOSValidationTest(startDate, endDate, cardNumber, txnNumber, description);
    }

    @Test(dataProvider = "txnSearchDataUPI", priority = 6, enabled = false)
    public void verifyUPIPOS(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        runPOSValidationTest(startDate, endDate, cardNumber, txnNumber, description);
    }

    // ----------------- Data Providers -----------------

    @DataProvider(name = "txnSearchDataVisa")
    public Object[][] txnSearchDataVisa() throws IOException {
        return loadExcelData("src/test/resources/SearchTestData_Visa_Copy.xlsx");
    }

    @DataProvider(name = "txnSearchDataMC")
    public Object[][] txnSearchDataMC() throws IOException {
        return loadExcelData("src/test/resources/SearchTestData_MC.xlsx");
    }

    @DataProvider(name = "txnSearchDataAmex")
    public Object[][] txnSearchDataAmex() throws IOException {
        return loadExcelData("src/test/resources/SearchTestData_Amex.xlsx");
    }

    @DataProvider(name = "txnSearchDataDinners")
    public Object[][] txnSearchDataDinners() throws IOException {
        return loadExcelData("src/test/resources/SearchTestData_Dinners.xlsx");
    }

    @DataProvider(name = "txnSearchDataJCB")
    public Object[][] txnSearchDataJCB() throws IOException {
        return loadExcelData("src/test/resources/SearchTestData_JCB.xlsx");
    }

    @DataProvider(name = "txnSearchDataUPI")
    public Object[][] txnSearchDataUPI() throws IOException {
        return loadExcelData("src/test/resources/SearchTestData_UPI.xlsx");
    }

    private Object[][] loadExcelData(String filePath) throws IOException {
        ExcelReader reader = new ExcelReader(filePath, "SearchInputs");
        return reader.getAllRowsAsDataProvider(1, 5);
    }

}
