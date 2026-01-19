Feature: Add to Cart functionality

  Scenario: Add a product to the cart and verify its name
    Given I am on the homepage
    When the user clicks on "Shop Now"
    And the user adds the first product to the cart
    And the user clicks on "View Cart"
    Then the product name should be visible in the cart
