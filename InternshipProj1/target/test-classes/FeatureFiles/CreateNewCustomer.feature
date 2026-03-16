@sanity

Feature: Creation of New Customer for Guru99 app

  Background: 
    Given user is in the login page of the application
    And user enters the username as "mngr655701"
    And user enters the password as "AmEgaqA"
    When user clicks on the login button
    Then validate user is navigated to the user home page

  Scenario Outline: New Customer creation with unique credentials
    And user clicks in New Customer link
    And user enters the customername as "<customerName>"
    And user selects the Gender 
    And user enters Date of Birth as "<DOB>"
    And user enters the address as "<address>"
    And user enters the City as "<City>"
    And user enters the State as "<State>"
    And user enters the PIN as "<PIN>"
    And user enters the Mobile Number as "<MobileNumber>"
    And user enters the Email 
   And user passes the Password as "<Password>"
    When user clicks on Submit button
    Then validate the new customer is created
    And user captures the customer id
    And user closes the browser 

    Examples: 
      | customerName | Gender | DOB        | address  | City  | State | PIN   | MobileNumber |Password|
      | John         | male   | 06-08-1998 | km nagar | delhi | ncr   | 2153611 |    1234567890 | 123456|
