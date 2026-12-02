Feature: Filter Category
  Scenario: Customer to filter products by category
    Given the customer is on the store page
    When customer select the category "Accessories" in the dropdown
    Then customer should see the products related to "accessories" in the results
