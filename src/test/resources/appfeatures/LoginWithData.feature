Feature: Login functionality validation with data
Scenario: Login with set of credentials
Given user should be at login page
When user enters username as "testuser"
And user enters password as "Test@1234"
And user clicks on login 1.55 button
Then user should get logged into application