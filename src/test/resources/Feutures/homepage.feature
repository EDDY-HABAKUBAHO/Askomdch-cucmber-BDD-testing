Feature: AskOMDCH Homepage

  Scenario: Homepage loads successfully
    Given I am on the homepage
    Then the homepage should be displayed

  Scenario: View products from Shop section
    Given I am on the homepage
    When I click on Shop Now
    Then I should see product listings
