Feature: Login Functionality

  Scenario: Successful login with valid credentials
    Given User is on the login page
    When User enters valid username and password
    And Clicks on the login button
    Then User should be navigated to the dashboard

  Scenario: Failed login with invalid credentials
    Given User is on the login page
    When User enters invalid username or password
    And Clicks on the login button
    Then User should see an error message
