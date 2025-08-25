Feature:placeorder

Scenario Outline:Placing the order successfully

Given user is on the login page
When the user enter username as "<Username>" and password as "<Password>" and click the login button
And the user selects the product 
And the user clickls on Add to Cart button
And the user clcik on the cart icon
And the user click on the checkout buttonAnd the user enter cutomer information and clcik continue button
And the user verifies the product and click Finish button
And the  user clcik the logout button
Then the user validate the login button in the login page

Examples:
| Username | Password |
| standard_user | secret_sauce |