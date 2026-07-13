Feature: Practo Hospital Finder Validations

  Scenario: Verify the Practo home page loads with the correct title
    Given The user is on the Home Page
    Then the page title should contain "Practo"

  Scenario: Find top hospitals in Bangalore based on custom criteria
    Given The user is on the Home Page
    When The user enters Bangalore and searches for hospitals
    And The user is on the hospital list page
    Then The user will get a list of the filtered hospitals