Feature: Invalid Details Form Validation

  Scenario: The user enters invalid details in the form
    Given The user is on the Home Page
    When The user navigates to the Corporate Form Page
    And The user fills the form with invalid details
    Then The user should see a validation error message