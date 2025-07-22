package org.bdotransact.utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.bdotransact.test.BaseTest;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.lang.reflect.Field;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = BaseTest.extent.createTest(result.getName());
        test.log(Status.FAIL, "Test Failed: " + result.getThrowable());

        try {
            Object currentClass = result.getInstance();
            Field driverField = currentClass.getClass().getSuperclass().getDeclaredField("driver");
            driverField.setAccessible(true);
            Object driverObject = driverField.get(currentClass);

            if (driverObject instanceof org.openqa.selenium.WebDriver driver) {
                String path = ScreenshotUtil.captureScreenshot(driver, result.getName());
                test.addScreenCaptureFromPath(path);
            }
        } catch (Exception e) {
            test.warning("Could not capture screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        //BaseTest.extent.createTest(result.getName()).log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        BaseTest.extent.createTest(result.getName()).log(Status.SKIP, "Test Skipped");
    }
}
