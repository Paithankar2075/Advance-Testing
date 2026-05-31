Feature: Login functionality
Scenario: Login to application with correct credentials
Given I am at the login page
When I enter username
And I enter password
And I click on login button
Then I should be able to login

Scenario: Validate title of page
Given I am at the login page
Then page title should display