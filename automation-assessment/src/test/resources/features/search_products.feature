Feature: Search Products
  Scenario Outline:Searching Products
    Given Customer is on the Store Page
    When Customer enters the "<product_name>" in the search field
    When Customer clicks the "Search" Button
    Then Customer sees the "<product_name> <product_price> <product_description>" on product description page
    Examples:
        |product_name|product_price|product_description|
        |anchor bracelet |$10.00 | this is custom product description |