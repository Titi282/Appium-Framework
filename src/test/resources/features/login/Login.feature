@Login
Feature: Login Feature Test

  As a user, I want to login so that I can book movie ticket

  @Login_01 @regression
  Scenario: Verify login successfully with valid account
    Given user is on the login page
    When user login with account "bod@example.com" and password "10203040"
    Then catalog page is displayed
    And logout menu item displayed

  @Login_02 @smoke
  Scenario: Verify login failed with invalid account
    Given user is on the login page
    When user login with account "" and password ""
