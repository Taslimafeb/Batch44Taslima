@functional
Feature:Automation Exercise login testing
Description: User should already have an account in Automation Exercise
#Background:
@TC1 @smoke @regression
Scenario Outline: As a user , I want to login to the Automation Exrrcise site with valid credentials, so that I can use the website
Given Open the browser
And pass the Automation URL "<URL>"
When click on the login button 
And Enter the username "<user name>"
And Enter the password "<password>"
And click on Login button
Then Validate Login is Successful
Given Quit the browser
Examples:
|URL                             | user name             | password   |
|https://automationexercise.com/|akhtertaslima@gmail.com | Reham@2010|

