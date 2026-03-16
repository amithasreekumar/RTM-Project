Feature: Create new Account using existing customer id

  Background: 
    Given user is in the login page of the application
    And user enters the username as "mngr655701"
    And user enters the password as "AmEgaqA"
    When user clicks on the login button
    Then validate user is navigated to the user home page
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

  Scenario Outline: Validate id we can create New Account using customer id
    And user clicks on New Account link
    And user enters the customer id
    And user selects the Account type
    And user enters the Initial deposit as "<Deposit>"
    When user clicks on Submit button
    Then validate the new Account is created
    And user captures the customer id
    And user closes the browser

    Examples: 
      | customerName | dOB        | address  | city  | state | pin    | mobileNumber | password  | AccountType | InitialDeposit |
      | John         | 06-08-1998 | km nagar | delhi | ncr   | 713304 |   9832178797 | Test@1234 | Current     |           6000 |
