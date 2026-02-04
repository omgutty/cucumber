Feature: Login functionality

  As a registered user
  I want to login to the application
  So that I can access the dashboard and logout successfully

   @smoke @login
  Scenario: Successful login with valid credentials
    Given user opens application 
    When user enters username "admin@email.com"
    And user enter password "admin@123"
    And user clicks on login button
    Then user should be navigated to the dashboard page
	

	
