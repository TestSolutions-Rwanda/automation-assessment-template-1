Feature: Sorting Product

  Background:
    Given Customer is on store page

  Scenario Outline: Customer to sort product
    When Customer select "<sortValue>"
    Then System displays the product sorted "<direction>" by price

    Examples:
      | sortValue  | direction |
      | price      | asc       |
      | price-desc | desc      |