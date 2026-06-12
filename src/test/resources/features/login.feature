Feature: Login Functionality

  @SmokeTest @Regression
  Scenario: Successful login with valid credentials
    Given User navigates to login page
    When the user clicks the Signup or login button
    When User performs login with username "ranjitsumeru@gmail.com" and password "Ranjit@12345"
    And User clicks login button

  @Regression
  Scenario: Successful login with valid credentials and logout
    Given User navigates to login page
    When the user clicks the Signup or login button
    When User performs login with username "ranjitsumeru@gmail.com" and password "Ranjit@12345"
    And User clicks login button
    And the user clicks on the Logout button

  @Regression @SmokeTest
  Scenario: User Cannot Log In with an Invalid Username
    Given User navigates to login page
    When the user clicks the Signup or login button
    When User performs login with username "ranjitsumeru@gmail.com123" and password "Ranjit@12345"
    And User clicks login button

  @Regression
  Scenario: User Cannot Log In with an Invalid password
    Given User navigates to login page
    When the user clicks the Signup or login button
    When User performs login with username "ranjitsumeru@gmail.com" and password "Ran5@#####"
    And User clicks login button

  #Scenario: Unsuccessful login with invalid credentials
    #Given User navigates to login page
    #When User performs login with username "invaliduser" and password "Ranjit@12345"
    #Then Error message should be displayed
    #And Error message should contain "Invalid credentials"

  #Scenario: Login with empty username
    #Given User navigates to login page
    #When User enters password "password123"
    #And User clicks login button
    #Then Error message should be displayed
    #And Error message should contain "Username is required"

  #Scenario: Login with empty password
    #Given User navigates to login page
    #When User enters username "testuser"
    #And User clicks login button
    #Then Error message should be displayed
    #And Error message should contain "Password is required"

