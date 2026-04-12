package com.selenium.actionsdemo;

import com.selenium.base.BaseTest;
import com.selenium.listeners.TestListener;
import com.selenium.utilities.AllureLogger;
import io.qameta.allure.*;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class, com.selenium.listeners.CustomReporter.class})
@Feature("Drag and Drop Actions")
public class DragAndDropDemoTest extends BaseTest {

    @Test(priority = 1, groups = "SmokeTest")
    @Description("Open the application for Drag and Drop demo")
    @Severity(SeverityLevel.NORMAL)
    public void openApplicationForDragAndDrop(){
        AllureLogger.logStep("Opening application for Drag and Drop demonstration");
        actionsPage.openApplicationForDragAndDrop();
        AllureLogger.logSuccess("Application opened successfully for Drag and Drop demo");
        System.out.println("D");
    }
    
    @Test(priority = 2, groups = "SmokeTest")
    @Description("Perform drag and drop operation")
    @Severity(SeverityLevel.NORMAL)
    public void performDragAndDrop(){
        AllureLogger.logStep("Performing drag and drop operation");
        AllureLogger.logAction("Drag and Drop", "Dragging source element to target location");
        actionsPage.dragAndDropDemo();
        AllureLogger.logSuccess("Drag and drop operation completed successfully");
    }
}
