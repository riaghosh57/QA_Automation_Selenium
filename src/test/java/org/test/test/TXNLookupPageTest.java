package org.test.test;

import org.test.pages.TransactionLookupPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;

public class TXNLookupPageTest extends BaseTest {
    private TransactionLookupPage transactionLookupPage;

    @BeforeClass
    public void initPageObjects() {
        transactionLookupPage = new TransactionLookupPage(driver);
    }

    @Test(
            dependsOnMethods = "testLogin",
            priority = 1,
            dataProvider = "txnSearchData",
            description = "Searches for transactions using provided date and card number", enabled = true
    )
    public void testTXNSearch(String startDate, String endDate, String cardNumber) throws IOException {
        transactionLookupPage.navigateToTxnLookupPage();
        transactionLookupPage.searchForTxn(startDate, endDate, cardNumber);
    }


    @Test(priority = 2, description = "Clicks on transaction view link", enabled = true)
    public void testTxnViewLink() {
        transactionLookupPage.navigateToTxnDetailsPage("");
    }


    @Test(priority = 3, description = "Test Failed Scenario", enabled = true)
    public void testFailedCase() throws IOException {
        String actualTitle = driver.getTitle();
        System.out.println("Page Title: " + actualTitle);
        String expectedTitle = "Hi";
        Assert.assertEquals(actualTitle, expectedTitle, "Page title after login does not match!");
    }

}
