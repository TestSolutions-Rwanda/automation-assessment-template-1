Feature: Log in
  As a user
  @login
  Scenario: Log in with valid credentials
    Given The customer is on the acount page
    When The customer enters <email_address>
    And The customer enters a password
    And The customer clicks the "LOG IN" button
    Then The user should access the dashboard with a amessage: Hello <user_name> (not <user_name>? Log out)

