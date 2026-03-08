package com.selenium.pageobjects;

import com.selenium.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v141.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class GooglePage extends BaseTest {
    WebDriver driver;
    public GooglePage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath="//textarea[@name='q']")
    public WebElement googleSearchDropdown;

    public void openGoogleeAndSelectDynamicDropdownValue() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.navigate().to("https://google.com");
        List<String> allWindowHandles = driver.getWindowHandles().stream().toList();
        System.out.println(allWindowHandles);
        for (String handle : allWindowHandles) {
            if (!handle.equals(parentWindowHandle) && !handle.equals(parentWindowHandleOne)) {
                parentWindowHandleTwo = driver.getWindowHandle();
                driver.switchTo().window(handle);
                break;
            }
        }
        googleSearchDropdown.sendKeys("Selenium");
        Thread.sleep(5000);
        List<WebElement> selearList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul[@role='listbox']//li")));
        for (WebElement element : selearList) {
            System.out.println(element.getText());
            if (element.getText().contains("selenium webdriver")) {
                element.click();
                Thread.sleep(2000);
                break;
            }
        }
//        driver.switchTo().window(parentWindowHandle);
    }
}
