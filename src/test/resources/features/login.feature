Feature: login

  Scenario: Successful login with valid credentials
    Given Didier is on the login page
    When the user enters valid credentials
    Then the user should be redirected to the dashboard
    And  the user sees a welcome message
