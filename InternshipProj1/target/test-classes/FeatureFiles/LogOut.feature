@sanity
Feature: LogOut from the Guru99 application


Background: 
 Given user is in the login page of the application
    And user enters the username as "mngr655701"
    And user enters the password as "AmEgaqA"
    When user clicks on the login button
    Then validate user is navigated to the user home page
     

Scenario: Verify LogOut fuction is working fine 
When user clicks on Log out button
Then popup is displayed 
And handle the popup alert
And Verify user is redirected to the Login page
And user closes the browser

