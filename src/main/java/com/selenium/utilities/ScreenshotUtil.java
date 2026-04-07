package com.selenium.utilities;

import com.selenium.base.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil extends BaseTest {
//    static WebDriver driver;
//    public ScreenshotUtil(WebDriver driver)    {
//        this.driver = driver;
//        PageFactory.initElements(driver, this);
//    }
//
//    public static String takeScreenshot(String testName) {
//        String basePath = System.getProperty("user.dir") + "/screenshots/";
//        String finalPath = "";
//
//        try {
//            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
//
//            // Create folder if not exists
//            File directory = new File(basePath);
//            if (!directory.exists()) {
//                directory.mkdirs();
//            }
//
//            // Take screenshot
//            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//
//            // Final path
//            finalPath = basePath + testName + "_" + timestamp + ".png";
//
//            FileUtils.copyFile(srcFile, new File(finalPath));
//
//            System.out.println("📸 Screenshot taken: " + finalPath);
//
//        } catch (IOException e) {
//            System.out.println("❌ Error while taking screenshot: " + e.getMessage());
//        }
//
//        return finalPath;
//    }


        public static String takeScreenshot(WebDriver driver, String testName) {
            String basePath = System.getProperty("user.dir") + "/screenshots/";
            String finalPath = "";

            try {
                if (driver == null) {
                    throw new RuntimeException("Driver is null. Cannot capture screenshot.");
                }

                String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

                File directory = new File(basePath);
                if (!directory.exists()) {
                    directory.mkdirs();
                }

                File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

                finalPath = basePath + testName + "_" + timestamp + ".png";

                FileUtils.copyFile(srcFile, new File(finalPath));

                System.out.println("📸 Screenshot taken: " + finalPath);

            } catch (IOException e) {
                System.out.println("❌ Error while taking screenshot: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("❌ Screenshot capture failed: " + e.getMessage());
            }

            return finalPath;
        }
}
