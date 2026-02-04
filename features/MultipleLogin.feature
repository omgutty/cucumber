Feature: Login functionality
  As a registered user
  I want to login to the application
  So that I can access the dashboard and logout successfully

  @smoke @multilogin
  Scenario Outline: : Successful login with valid credentials
    Given user opens application as 
    When user enters username as "<user>"
    And user enter password as "<pass>"
    And user clicks on login button
    Then user should see message "<message>"

    Examples:
      | user             | pass       | message                   |
      | admin@email.com  | admin@123  | user not found            |
      | admin2@email.com | Admin2@123 | Credentials are incorrect |
      | admin3@email.com | Admin3@123 | user locked               |
