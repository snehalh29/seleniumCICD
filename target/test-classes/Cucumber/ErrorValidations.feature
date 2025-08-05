
@tag
Feature: ErrorValidation
  I want to use this template for my feature file

  @Regression
  Scenario Outline: Title of your scenario outline
    Given I landed on ECommerce page
    When Logged in with username <name> and <password>
    Then "Incorrect email or password." message is displayed

    Examples: 
     | name            | password         
     | testing@123.com | December@2023#26 