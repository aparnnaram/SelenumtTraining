package com.selenium.stepdefinitions;

import com.selenium.base.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login extends BaseTest {

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        getDriver().get("https://acme-test.uipath.com/login");
        System.out.println("User is on the login page");
    }
    @When("I enter valid username and password")
    public void i_enter_valid_username_and_password() {
        loginPage.enterEmail("ramanswamy@rediffmail.com");
        loginPage.enterPassword("EKY9GJ");
        System.out.println("User enters valid username and password");
    }
    @And("I click on the login button")
    public void i_click_on_the_login_button() {
        loginPage.clickOnLoginButton();
        System.out.println("User clicks on the login button");
    }
    @Then("I should be redirected to the dashboard page")
    public void i_should_be_redirected_to_the_dashboard_page() {
        dashboardPage.validateLoginSuccessful();
        System.out.println("User is redirected to the dashboard page");
    }

}
