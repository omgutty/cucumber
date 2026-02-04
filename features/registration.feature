Feature: User Registration functionality

  As a new user
  I want to register into the application
  So that I can login and access the application features

  @smoke @signup
  Scenario: Successful user registration with valid details
    Given user opens application "https://freelance-learn-automation.vercel.app/login"
    When user clicks on new user link
    And user enters name "Om Namassivaya"
    And user enters email "om.testuser@gmail.com"
    And user enters password "Test@1234"
    And user selects interest as "Java"
    And user selects gender as "Male"
    And user selects state as "Goa"
    And user selects hobbies as "Reading"
    And user clicks on signup button
    Then user should be registered successfully message
