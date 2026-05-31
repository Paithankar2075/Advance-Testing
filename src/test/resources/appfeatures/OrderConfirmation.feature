Feature: Placing order validation
Scenario: Order confirmation post to product addition
Given I should be at the product page
When I click on add to cart button
Then Product should get added to cart
When I click on place order
Then Order should get placed

Scenario: Validate the confirmation message of order
Given product is already added to cart
When I place the order
Then Order confirmation message should display