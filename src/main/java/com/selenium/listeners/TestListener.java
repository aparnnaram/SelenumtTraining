package com.selenium.listeners;

import com.aventstack.extentreports.Status;
import com.selenium.base.BaseTest;
import com.selenium.reports.ExtentManager;
import com.selenium.reports.ExtentTestManager;
import com.selenium.utilities.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.MediaEntityBuilder;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentManager.getInstance();
    }
    @Override
    public void onTestStart(org.testng.ITestResult result) {
        System.out.println("Test is starting: " + result.getName());
        String packageName = result.getTestClass().getRealClass().getPackage().getName();
        String className = result.getTestClass().getRealClass().getSimpleName();
        String methodName = result.getMethod().getMethodName();
//        ExtentTestManager.createTest(className + " :: " + methodName);
        ExtentTestManager.createTest(packageName);
        ExtentTestManager.createTest(className);
        ExtentTestManager.createTest(methodName);

        ExtentTestManager.getTest().log(Status.INFO, "Test execution started");
        
        // Add custom log message to Allure Report
        String testStartMessage = "Test Started: " + className + "." + methodName;
        Allure.step(testStartMessage);
        Allure.addDescription("Package: " + packageName + "\nClass: " + className + "\nMethod: " + methodName);
    }

    @Override
    public void onTestSuccess(org.testng.ITestResult result) {
        System.out.println("Test passed: " + result.getName());
        String screenshotPath = ScreenshotUtil.takeScreenshot(((BaseTest) result.getInstance()).getDriver(), result.getName());
        try {
            ExtentTestManager.getTest().pass(
                    "Test Passed",
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build()
            );
        } catch (Exception e) {
            ExtentTestManager.getTest().pass("Test Passed (screenshot could not be attached)");
        }

        ExtentTestManager.getTest().log(Status.INFO, "Execution completed successfully");
        
        // Add custom log message to Allure Report
        String testSuccessMessage = "✓ Test Passed: " + result.getName();
        Allure.step(testSuccessMessage);
        Allure.addDescription("Test Status: PASSED\nExecution Time: " + 
                             (result.getEndMillis() - result.getStartMillis()) + " ms");
    }


    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("❌Test failed: " + result.getName());

        Object currentClass = result.getInstance();

        if (currentClass instanceof BaseTest) {
            WebDriver driver = ((BaseTest) currentClass).getDriver();
            ScreenshotUtil.takeScreenshot(driver, result.getName());
        } else {
            System.out.println("❌ Could not capture screenshot: Test class is not instance of BaseTest");
        }
        String screenshotPath = ScreenshotUtil.takeScreenshot(((BaseTest) result.getInstance()).getDriver(), result.getName());
        ExtentTestManager.getTest().fail(result.getThrowable());

        try {
            ExtentTestManager.getTest().fail(
                    "Failure Screenshot",
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build()
            );
        } catch (Exception e) {
            ExtentTestManager.getTest().fail("Screenshot could not be attached");
        }
        
        // Add custom log message to Allure Report
        String failureMessage = "✗ Test Failed: " + result.getName();
        Allure.step(failureMessage);
        String exceptionMessage = result.getThrowable() != null ? result.getThrowable().getMessage() : "No error message";
        Allure.addDescription("Test Status: FAILED\nError: " + exceptionMessage + 
                             "\nExecution Time: " + (result.getEndMillis() - result.getStartMillis()) + " ms");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test skipped: " + result.getName());
        String screenshotPath = ScreenshotUtil.takeScreenshot(((BaseTest) result.getInstance()).getDriver(), result.getName());
        ExtentTestManager.getTest().skip("Test Skipped");

        if (result.getThrowable() != null) {
            ExtentTestManager.getTest().skip(result.getThrowable());
        }

        try {
            ExtentTestManager.getTest().skip(
                    "Skip Screenshot",
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build()
            );
        } catch (Exception e) {
            ExtentTestManager.getTest().skip("Screenshot could not be attached");
        }
        
        // Add custom log message to Allure Report
        String skipMessage = "⊘ Test Skipped: " + result.getName();
        Allure.step(skipMessage);
        String skipReason = result.getThrowable() != null ? result.getThrowable().getMessage() : "No skip reason provided";
        Allure.addDescription("Test Status: SKIPPED\nReason: " + skipReason);
    }
    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.getInstance().flush();
        ExtentTestManager.unload();
    }
}
