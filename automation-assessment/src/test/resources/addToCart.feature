Feature: Add to Cart
  Rule: from home page
     Scenario: Add product from list of products on Homepage
       Given I am on homepage
       When I click on "ADD TO CART" button on "Blue Shoes" card
       Then the system should display a check icon in button of "Blue Shoes" card
       Then a link of view cart on "Blue Shoes" should be displayed