Feature: Validate login functionality

  Scenario: User should be able to login with valid credentials
    Given I am on the login page
    When I enter valid username and password
    And I click on the login button
    Then I should be redirected to the dashboard page




