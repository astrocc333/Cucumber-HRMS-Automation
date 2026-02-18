Feature: Login related scenarios

  @positive
  Scenario: valid admin login
    Given user is able to access HRMS application
    When user enters valid username and password
    And user clicks on login button
    Then user is able to see dashboard page


  @negative
  Scenario Outline: Invalid login attempts
    Given user is able to access HRMS application
    When user enters username "<username>" and password "<password>"
    And user clicks on login button
    Then user should see "<errorMessage>" error message
    And user can attempt to login again

    Examples:
      | username | password  | errorMessage        |
      |          | admin123  | Required            |
      | Admin    |           | Required            |
      | wrong    | wrong123  | Invalid credentials |
      | Admin    | wrong123  | Invalid credentials |

