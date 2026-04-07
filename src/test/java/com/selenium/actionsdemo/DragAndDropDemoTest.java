package com.selenium.actionsdemo;

import com.selenium.base.BaseTest;
import com.selenium.listeners.TestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class, com.selenium.listeners.CustomReporter.class})
public class DragAndDropDemoTest extends BaseTest {

    @Test(priority = 1, groups = "SmokeTest")
    public void openApplicationForDragAndDrop(){
        actionsPage.openApplicationForDragAndDrop();
    }
    @Test(priority = 2, groups = "SmokeTest")
    public void performDragAndDrop(){
        actionsPage.dragAndDropDemo();
    }
}
