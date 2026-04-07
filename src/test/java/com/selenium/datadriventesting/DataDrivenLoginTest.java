package com.selenium.datadriventesting;

import com.selenium.base.BaseTest;
import com.selenium.listeners.TestListener;
import com.selenium.utilities.ExcelUtils;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class,com.selenium.listeners.CustomReporter.class})
public class DataDrivenLoginTest extends BaseTest {

    @Test(priority = 1, dataProvider = "loginTestDataUsingExcel",groups = "RegressionTest")
    public void loginTest(String email, String password, String expectedResult){
        if(expectedResult.equals("valid")) {
            loginPage.enterEmail(email);
            loginPage.enterPassword(password);
            loginPage.clickOnLoginButton();
            dashboardPage.validateLoginSuccessful();
        }
        else if(expectedResult.equals("invalid")){
            loginPage.enterEmail(email);
            loginPage.enterPassword(password);
            loginPage.clickOnLoginButton();
            loginPage.validateErrorMessage();
        }
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData(){
        return new Object[][]{
                {"rama@gmail.com", "pass1","invalid"},
                {"arul@gmail.com", "EKY9GJ","invalid"},
                {"ramanswamy@rediffmail.com", "pass3","invalid"},
                {"ramanswamy@rediffmail.com","EKY9GJ","valid"}
        };
    }
    @DataProvider(name = "loginTestDataUsingExcel")
    public static Object[][] getLoginDataUsingExcel() {
        String filePath = System.getProperty("user.dir") + "/src/test/resources/testdata/LoginTestData.xlsx";
        String sheetName = "Sheet1";

        return ExcelUtils.getExcelData(filePath, sheetName);
    }
}
