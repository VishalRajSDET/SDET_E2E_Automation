Feature: SauceDemo Login

  Background:
    Given I am on login page

  @Test1 @Regression
  Scenario: Invalid login attempt
    When I login with valid credentials "invalidUser" and "InvalidPass"
    Then I should see the message "Epic sadface: Username and password do not match any user in this service"

  @Test2
  Scenario Outline: Successful login
    When I login with valid credentials "<username>" and "<password>"

    Examples:
      | username      | password     |
      | wrong_user    | secret_sauce |
      | standard_user | wrong_pass   |
