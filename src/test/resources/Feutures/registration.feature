Feature: User Registration

  As a new user
  I want to register an account
  So that I can access my account dashboard

  Scenario: Successful user registration
    Given I am on the homepage
    When I click on the Account menu
    And I enter registration details
      | username | email                     | password            |
      | edgardHB | eddyDontknowyou@gmail.com | eddy-nonyabuss-2003 |
    And I click on the Register button
    Then I should see a welcome message containing the username
