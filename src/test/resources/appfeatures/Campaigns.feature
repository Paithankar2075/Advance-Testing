@campaigns
Feature: sending email campaign
@sanity
Scenario: create campaign
Given user should be at campaign page
When user click on create campaign button
And user enters information
Then campaign should get created

@regression
Scenario: schedule campaign
Given user should be at campaign page
When user click on schedule campaign
And user enters the schedule time
Then campaign should get scheduled

@functional @regression
Scenario: validate sent campaign
Given user should be at campaign page
When user clicks on the send campaign
Then user should see the sent count of email