
Feature: Shopping Cart

  As a customer
  I want to manage my shopping cart
  So that I can purchase products

  Background:
    Given the cart is empty

  @smoke
  Scenario: Add one item to the cart
    When the customer adds 1 "Pen"
    Then the cart should contain 1 "Pen"

  @smoke
  Scenario: Add the same item twice
    When the customer adds 2 "Pen"
    And the customer adds 3 "Pen"
    Then the cart should contain 5 "Pen"

  @smoke
  Scenario: Remove an item from the cart
    When the customer adds 2 "Pen"
    And the customer removes "Pen"
    Then the cart should contain 0 "Pen"

  @smoke
  Scenario: Empty cart total
    Then the cart total should be 0.00

  @regression
  Scenario: Calculate subtotal of mixed items
    When the customer adds 2 "Pen"
    And the customer adds 2 "Notebook"
    Then the cart subtotal should be 14.00

  @regression
  Scenario: Shipping charges apply
    When the customer adds 1 "Backpack"
    Then the shipping cost should be 5.00

  @regression
  Scenario: Free shipping
    When the customer adds 1 "Headphones"
    Then the shipping cost should be 0.00

  @negative
  Scenario: Reject zero quantity
    When the customer tries to add 0 "Pen"
    Then the error message should be "Quantity must be at least 1"

  @negative
  Scenario: Reject an eleventh unit
    When the customer adds 10 "Pen"
    And the customer tries to add 1 "Pen"
    Then the error message should be "Maximum quantity is 10"
    And the cart should contain 10 "Pen"

  @negative
  Scenario: Removed item must not exist
    When the customer adds 1 "Pen"
    And the customer adds 2 "Notebook"
    And the customer removes "Notebook"
    Then the cart should contain 1 "Pen"
    But the cart should not contain "Notebook"

  @regression
  Scenario Outline: Verify discounts and shipping
    When the customer adds <backpacks> Backpacks, <notebooks> Notebooks and <pens> Pens
    And the customer applies discount code "<code>"
    Then the discounted subtotal should be <discounted>
    And the shipping cost should be <shipping>
    And the discount error should be "<error>"

    Examples:
      | backpacks | notebooks | pens | code   | discounted | shipping | error        |
      | 1         | 2         | 0    | SAVE10 | 45.00      | 5.00     | NONE         |
      | 2         | 3         | 2    | SAVE20 | 99.00      | 0.00     | NONE         |
      | 2         | 4         | 0    | SAVE20 | 80.00      | 0.00     | NONE         |
      | 1         | 0         | 0    | WRONG  | 40.00      | 5.00     | Invalid code |
      | 1         | 1         | 2    | NONE   | 49.00      | 5.00     | NONE         |
      | 1         | 2         | 0    | NONE   | 50.00      | 0.00     | NONE         |
      | 1         | 4         | 0    | SAVE10 | 54.00      | 0.00     | NONE         |

  @regression
  Scenario: Add multiple items using Data Table
    When the customer adds these items
      | item     | quantity |
      | Pen      | 2        |
      | Notebook | 3        |
      | Backpack | 1        |
    Then the cart should contain 2 "Pen"
    And the cart should contain 3 "Notebook"
    And the cart should contain 1 "Backpack"
    And the cart subtotal should be $59.00
    And the shipping cost should be 0.00
    And the cart total should be $59.00
