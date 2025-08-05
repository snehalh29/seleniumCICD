
@tag
Feature: Purchase the order from eCommerce Website
  I want to use this template for my feature file

	Background: 
	Given I landed on ECommerce page

  @tag2
  Scenario Outline: Positive Test of Submitting the order
    Given Logged in with username <name> and <password>
    When I add product <productName> from Cart
    And Checkout <productName> and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on Confirmation Page

    Examples: 
      | name            | password         |  productName  |
      | testing@123.com | December@2023#26 |  ZARA COAT 3  |
      
