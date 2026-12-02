Feature: Search Product

  @negative

  Scenario Outline: Searching for a  non existing Product
    Given Customer is on Store page
    When Customer enters "<product_name>" in search field
    When Customer clicks on SEARCH button
    Then The System displays an error "<expectedMessage>"

    Examples:
      | product_name | expectedMessage                                      |
      | qwer         | No products were found matching your selection.
