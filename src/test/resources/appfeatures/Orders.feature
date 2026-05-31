Feature: Order information
Scenario: fetch current placed order details
Given user is at orders page
When user click on order button
And user click on current order
Then user should see current order details

Scenario: fetch previously placed order details
Given user is at orders page
When user click on order button
And user click on order history
Then user should see previously order details

Scenario: fetch cancelled order details
Given user is at orders page
When user click on order button
And user click on cancelled order
Then user should see cancelled order details