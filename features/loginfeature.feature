Feature: Login

  @sanity
  Scenario: Successful Login with valid credentials
    Given User launch chrome browser
    When User open URL "https://admin-demo.nopcommerce.com/login"
    And User enters Email as "admin@yourstore.com" and password as "admin"
    And click on login button
    Then Page title should be "Dashboard / nopCommerce administration"
    When User should click on logout link
    Then Page title should be "nopCommerce demo store. Login"
    And Close browser

  @regressio
  Scenario Outline: Successful Login with valid credentials for DDT
    Given User launch chrome browser
    When User open URL "https://admin-demo.nopcommerce.com/login"
    And User enters Email as "<email>" and password as "<password>"
    And click on login button
    Then Page title should be "Dashboard / nopCommerce administration"
    When User should click on logout link
    Then Page title should be "nopCommerce demo store. Login"
    And Close browser

    Examples:
      | email                     | password     |
      | admin@yourstore.com       | admin        |
    # | admin123@yourstore.com    | admin        |
    # | Bdcv12admin@yourstore.com | admin123     |
    # | admin@yourstore.com       | asd123@admin |
