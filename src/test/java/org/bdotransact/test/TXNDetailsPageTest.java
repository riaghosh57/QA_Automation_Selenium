package org.bdotransact.test;

import org.bdotransact.pages.TXNLookupDetailsPage;
import org.bdotransact.pages.TransactionLookupPage;
import org.bdotransact.utils.ExcelReader;
import org.testng.Assert;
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


    @Test(dependsOnMethods = "testLogin",
            dataProvider = "txnSearchDataVisa",
            priority = 1,
            description = "Validates POS Data for multiple txns",
            enabled = true)
    public void verifyVISAPOSDataForMultipleTransactions(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        Reporter.log("📝 Running test: " + description, true);
        transactionLookupPage.navigateToTxnLookupPage();
        transactionLookupPage.searchForTxn(startDate, endDate, cardNumber);
        transactionLookupPage.navigateToTxnDetailsPage(txnNumber);
        boolean testresult = txnLookupDetailsPage.checkPOSData(cardNumber);
        if(!testresult){
            Assert.fail("❌ POS Data mismatch for card: " + cardNumber + "  Transaction Type: " + description);
        }
        else {
            Assert.assertTrue(true, "✅ POS Data matched for card: " + cardNumber + "  Transaction Type: " + description);
        }
    }

    @Test(
            dataProvider = "txnSearchDataMC",
            priority = 2,
            description = "Validates POS Data for multiple txns",
            enabled = true)
    public void verifyMCPOSDataForMultipleTransactions(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        Reporter.log("📝 Running test: " + description, true); // 'true' makes it show in console too
        transactionLookupPage.navigateToTxnLookupPage();
        transactionLookupPage.searchForTxn(startDate, endDate, cardNumber);
        transactionLookupPage.navigateToTxnDetailsPage(txnNumber);
        boolean testresult = txnLookupDetailsPage.checkPOSData(cardNumber);
        if(!testresult){
            Assert.fail("❌ POS Data mismatch for card: " + cardNumber + "  Transaction Type: " + description);
        }
        else {
            Assert.assertTrue(true, "✅ POS Data matched for card: " + cardNumber + "  Transaction Type: " + description);
        }
    }

    @Test(
            dataProvider = "txnSearchDataAmex",
            priority = 3,
            description = "Validates POS Data for multiple txns",
            enabled = true)
    public void verifyAmexPOSDataForMultipleTransactions(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        Reporter.log("📝 Running test: " + description, true);
        transactionLookupPage.navigateToTxnLookupPage();
        transactionLookupPage.searchForTxn(startDate, endDate, cardNumber);
        transactionLookupPage.navigateToTxnDetailsPage(txnNumber);
        boolean testresult = txnLookupDetailsPage.checkPOSData(cardNumber);
        if(!testresult){
            Assert.fail("❌ POS Data mismatch for card: " + cardNumber + "  Transaction Type: " + description);
        }
        else {
            Assert.assertTrue(true, "✅ POS Data matched for card: " + cardNumber + "  Transaction Type: " + description);
        }
    }

    @Test(
            dataProvider = "txnSearchDataDinners",
            priority = 4,
            description = "Validates POS Data for multiple txns",
            enabled = true)
    public void verifyDinnersPOSDataForMultipleTransactions(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        Reporter.log("📝 Running test: " + description, true);
        transactionLookupPage.navigateToTxnLookupPage();
        transactionLookupPage.searchForTxn(startDate, endDate, cardNumber);
        transactionLookupPage.navigateToTxnDetailsPage(txnNumber);
        boolean testresult = txnLookupDetailsPage.checkPOSData(cardNumber);
        if(!testresult){
            Assert.fail("❌ POS Data mismatch for card: " + cardNumber + "  Transaction Type: " + description);
        }
        else {
            Assert.assertTrue(true, "✅ POS Data matched for card: " + cardNumber + "  Transaction Type: " + description);
        }
    }

    @Test(
            dataProvider = "txnSearchDataJCB",
            priority = 5,
            description = "Validates POS Data for multiple txns",
            enabled = true)
    public void verifyJCBPOSDataForMultipleTransactions(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        Reporter.log("📝 Running test: " + description, true);
        transactionLookupPage.navigateToTxnLookupPage();
        transactionLookupPage.searchForTxn(startDate, endDate, cardNumber);
        transactionLookupPage.navigateToTxnDetailsPage(txnNumber);
        boolean testresult = txnLookupDetailsPage.checkPOSData(cardNumber);
        if(!testresult){
            Assert.fail("❌ POS Data mismatch for card: " + cardNumber + "  Transaction Type: " + description);
        }
        else {
            Assert.assertTrue(true, "✅ POS Data matched for card: " + cardNumber + "  Transaction Type: " + description);
        }
    }

    @Test(
            dataProvider = "txnSearchDataUPI",
            priority = 6,
            description = "Validates POS Data for multiple txns",
            enabled = true)
    public void verifyUPIPOSDataForMultipleTransactions(String startDate, String endDate, String cardNumber, String txnNumber, String description) throws IOException {
        Reporter.log("📝 Running test: " + description, true);
        transactionLookupPage.navigateToTxnLookupPage();
        transactionLookupPage.searchForTxn(startDate, endDate, cardNumber);
        transactionLookupPage.navigateToTxnDetailsPage(txnNumber);
        boolean testresult = txnLookupDetailsPage.checkPOSData(cardNumber);
        if(!testresult){
            Assert.fail("❌ POS Data mismatch for card: " + cardNumber + "  Transaction Type: " + description);
        }
        else {
            Assert.assertTrue(true, "✅ POS Data matched for card: " + cardNumber + "  Transaction Type: " + description);
        }
    }

    @DataProvider(name = "txnSearchDataVisa")
    public Object[][] txnSearchDataVisa() throws IOException {
        String filePath = "src/test/resources/SearchTestData_Visa.xlsx";
        String sheetName = "SearchInputs";
        ExcelReader reader = new ExcelReader(filePath, sheetName);
        return reader.getAllRowsAsDataProvider(1, 5);
    }

    @DataProvider(name = "txnSearchDataMC")
    public Object[][] txnSearchDataMC() throws IOException {
        String filePath = "src/test/resources/SearchTestData_MC.xlsx";
        String sheetName = "SearchInputs";
        ExcelReader reader = new ExcelReader(filePath, sheetName);
        return reader.getAllRowsAsDataProvider(1, 5);
    }

    @DataProvider(name = "txnSearchDataAmex")
    public Object[][] txnSearchDataAmex() throws IOException {
        String filePath = "src/test/resources/SearchTestData_Amex.xlsx";
        String sheetName = "SearchInputs";
        ExcelReader reader = new ExcelReader(filePath, sheetName);
        return reader.getAllRowsAsDataProvider(1, 5);
    }

    @DataProvider(name = "txnSearchDataDinners")
    public Object[][] txnSearchDataDinners() throws IOException {
        String filePath = "src/test/resources/SearchTestData_Dinners.xlsx";
        String sheetName = "SearchInputs";
        ExcelReader reader = new ExcelReader(filePath, sheetName);
        return reader.getAllRowsAsDataProvider(1, 5);
    }
    @DataProvider(name = "txnSearchDataJCB")
    public Object[][] txnSearchDataJCB() throws IOException {
        String filePath = "src/test/resources/SearchTestData_JCB.xlsx";
        String sheetName = "SearchInputs";
        ExcelReader reader = new ExcelReader(filePath, sheetName);
        return reader.getAllRowsAsDataProvider(1, 5);
    }

    @DataProvider(name = "txnSearchDataUPI")
    public Object[][] txnSearchDataUPI() throws IOException {
        String filePath = "src/test/resources/SearchTestData_UPI.xlsx";
        String sheetName = "SearchInputs";
        ExcelReader reader = new ExcelReader(filePath, sheetName);
        return reader.getAllRowsAsDataProvider(1, 5);
    }

    @DataProvider(name = "txnSearchData")
    public Object[][] txnSearchData() {
        return new Object[][]{
                {"12/06/2025", "13/06/2025", "5125712006271109"},
                {"25/06/2025", "26/06/2025", "6250330106935104"}
                // Add more test data sets as needed
        };

    }

    @DataProvider(name = "txnSearchData2")
    public Object[][] txnSearchData2() {
        return new Object[][]{
                {"12/06/2025", "13/06/2025", "5125712006271109", "3341663549721481.232"},
                {"25/06/2025", "26/06/2025", "6250330106935104", "0001000150925409.325"},
                // Add more rows with distinct data
        };
    }
}
