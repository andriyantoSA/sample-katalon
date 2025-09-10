Feature: Menambahkan itempada chart
Scenario Outline: 
Given User add item to Cart
| productName |
| <product1> |
| <product2> |
| <product3> |
When User click cart
Then User success add item to cart

Examples: 
| product1 | product2 | product3 |
| Sauce Labs Backpack | Sauce Labs Onesie | Sauce Labs Fleece Jacket |