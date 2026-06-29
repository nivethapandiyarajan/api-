@Login
Feature: Login Module API Automation

  Scenario: Get user logtoken from login endpoint
    Given User add header
    When User add basic authentication for login
    And User send "POST" request for login endpoint
    Then User verify the status code is 200
    Then User verify the login response body first_name as "Vinoth" and get the logtoken saved
