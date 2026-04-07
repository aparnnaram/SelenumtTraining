package com.selenium.actionsdemo;

import com.selenium.base.BaseTest;
import com.selenium.listeners.TestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class,com.selenium.listeners.CustomReporter.class})
public class KeyboardDemoTest extends BaseTest {
    @Test(priority = 1, groups = "SmokeTest")
    public void openAppllicationForActionsDemo(){
        actionsPage.openApplicationForKeyboardDemo();
    }
    @Test(priority = 2, groups = "SmokeTest")
    public void performKeyboardActions() throws InterruptedException {
        actionsPage.keyboardActionsDemo();
        Thread.sleep(2000);
    }
}
