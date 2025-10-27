Feature: Customers

  Background: Common for all scenario's
    Given User launch chrome browser
    When User open URL "https://admin-demo.nopcommerce.com/login"
    And User enters Email as "admin@yourstore.com" and password as "admin"
    And click on login button
    Then User can view Dashboard

  @sanity
  Scenario: Add new Customer
    When User click on customer menu
    And Click on customer menu option
    And click on add new button
    Then User can view Add a new customer page
    When User enter customer information
    And Click on save button
    Then User can view confirmation message "The new customer has been added successfully."
    And Close browser

  @regression
  Scenario: Search customer by email
    When User click on customer menu
    And Click on customer menu option
    And Enter customer email
    When User click on search button
    Then User should found email in the search table
    And Close browser

  @regression
  Scenario: Search customer by FirstName and LastName
    When User click on customer menu
    And Click on customer menu option
    And Enter customer first name
    And Enter customer last name
    When User click on search button
    Then User should found by firstname and lastname in the search table
    And Close browser
