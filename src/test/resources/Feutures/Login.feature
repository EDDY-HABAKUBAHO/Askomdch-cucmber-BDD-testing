Feature: User Login

  As a registered user
  I want to log into my account
  So that I can access my dashboard

  Scenario: Successful user login
    Given I am on the homepage
    When I click on the Account menu
    And I enter login details
      | username | password            |
      | umusaza | umusa123 |
    And I click on the Login button
    Then I should see a welcome message containing the username in the login
