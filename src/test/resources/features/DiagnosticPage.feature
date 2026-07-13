Feature: Diagnostic Page
  Scenario: Get the top cities
    Given The user is on the Home Page
    When The user navigates to the Diagnostic Page
    When The user is on Diagnostic Page
    Then the user should see the top cities
