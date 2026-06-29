Feature: Change Profile Pic Module API Automation

  Scenario: Verify change profile pic to the application through api
    Given User add header and bearer authorization for accessing change profile pic endpoint
    When User add form data to change profile pic by using "profile_picture"
    And User send "POST" request for change profile pic endpoint
    Then User verify the status code is 200
    And User verify the change profile pic response message matches "Profile updated Successfully"
