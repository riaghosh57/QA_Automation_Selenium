package org.bdotransact.test;

import org.bdotransact.pages.TXNLookupDetailsPage;
import org.bdotransact.pages.TransactionLookupPage;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.IOException;

public class TXNLookUpPageTest extends BaseTest {
    private TransactionLookupPage transactionLookupPage;
    private TXNLookupDetailsPage txnLookupDetailsPage;

    @BeforeClass
    public void initPageObjects() {
        transactionLookupPage = new TransactionLookupPage(driver);
        txnLookupDetailsPage = new TXNLookupDetailsPage(driver);
    }

    @Test(
            dependsOnMethods = "testLogin",
            priority = 1,
            dataProvider = "txnSearchData",
            description = "Searches for transactions using provided date and card number", enabled = false
    )
    public void testTXNSearch(String startDate, String endDate, String cardNumber) throws IOException {
        transactionLookupPage.navigateToTxnLookupPage();
        transactionLookupPage.searchForTxn(startDate, endDate, cardNumber);
    }

    @Test(priority = 2, description = "Clicks on transaction view link", enabled = false)
    public void testTxnViewLink() {
        transactionLookupPage.navigateToTxnDetailsPage("");
    }

    @Test(priority = 3, description = "Validates POS Data against Excel reference", enabled = false)
    public void testPOSData() throws IOException {
        txnLookupDetailsPage.checkPOSData();
    }


    @Test(priority = 4, description = "Test Failed Scenario", enabled = false)
    public void testFailedCase() throws IOException {
        String actualTitle = driver.getTitle();
        System.out.println("Page Title: " + actualTitle);
        String expectedTitle = "Hi";
        Assert.assertEquals(actualTitle, expectedTitle, "Page title after login does not match!");
    }

    @Test(dependsOnMethods = "testLogin",
            dataProvider = "txnSearchData2",
            priority = 5,
            description = "Validates POS Data for multiple txns",
            enabled = true)
    public void verifyPOSDataForMultipleTransactions(String startDate, String endDate, String cardNumber, String txnNumber) throws IOException {
        transactionLookupPage.navigateToTxnLookupPage();
        transactionLookupPage.searchForTxn(startDate, endDate, cardNumber);
        transactionLookupPage.navigateToTxnDetailsPage(txnNumber);
        txnLookupDetailsPage.checkPOSData();
    }

    @DataProvider(name = "txnSearchData")
    public Object[][] txnSearchData() {
        return new Object[][]{
                {"12/06/2025", "13/06/2025", "5125712006271109"},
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

    /*
    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        tearDown();
    }
    */
}
