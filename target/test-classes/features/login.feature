Feature: Login functionality

  Scenario: Valid login
    Given I am on the login page
    When I enter "student" and "Password123"
    And I click login
    Then I should see a success message
