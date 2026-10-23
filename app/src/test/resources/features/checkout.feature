@checkout
Feature: Checkout

  Background:
    Given I am signed in as "demo@example.com"

  @smoke
  Scenario: Adding a product shows it in the cart
    When I add the first product to my cart
    Then my cart shows 1 item(s)

  @regression
  Scenario Outline: Several products add up
    When I add the first product to my cart
    Then my cart shows <count> item(s)

    Examples:
      | count |
      | 1     |
      | 2     |

  # "I pay with a saved card" has no step definition on purpose:
  # Nexus QA should report it as an unbound step.
  @regression
  Scenario: Paying with a saved card
    When I add the first product to my cart
    And I check out
    And I pay with a saved card
    Then my cart shows 0 item(s)
