Feature: Signup functionality
Scenario Outline: signup to application
Given user is at signup page
When user enters name as "<name>" on the form
And user select gender as "<gender>"
And user select the slotnumber <slotnumber>
Then user gets created

Examples:
| name | slotnumber | gender |
| Eder | 1 | Male |
| Ron | 2 | Male |
| Diana | 3 | Female |
| Alex | 4 | Male |