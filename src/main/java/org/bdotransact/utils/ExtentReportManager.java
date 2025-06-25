package org.bdotransact.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
    private static ExtentReports extent;
    private static ExtentSparkReporter spark;

    public static ExtentReports getExtentReports() {
        if (extent == null) {
            spark = new ExtentSparkReporter("test-output/ExtentReport.html");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Project", "BDO Transact");
            extent.setSystemInfo("Tester", "Your Name");
        }
        return extent;
    }
}
