@sanity

Feature: Login feature

  Scenario Outline: Validate the login feature with correct credentials
    Given user is in the login page of the application
    And user enters the username as "<username>"
    And user enters the password as "<password>"
    When user clicks on the login button
    Then validate user is navigated to the user home page
     And user closes the browser 

    Examples: 
      | username   | password |
      | mngr655701 | AmEgaqA  |
