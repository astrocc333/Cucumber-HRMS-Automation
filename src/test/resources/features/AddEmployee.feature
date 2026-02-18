Feature: Add employee


  Background:
    When user clicks on PIM option
    And user clicks on Add employee option

  @sprint1
  Scenario: Adding the employee by firstname and lastname
    And user enters firstname and lastname
    And user clicks on save button
    Then employee added successfully

    Then system should generate employee id automatically

  Scenario: Add employee with employee ID
    When user clicks on PIM option
    And user clicks on Add employee option
    And user enters firstname lastname and employee id
    And user clicks on save button
    Then employee added successfully

  Scenario: User tries to add employee without required fields
    When user clicks on PIM option
    And user clicks on Add employee option
    And user clicks on save button
    Then user should see required error message

    And employee record should be present in database


