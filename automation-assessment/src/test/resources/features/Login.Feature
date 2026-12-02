Feature: Login
  Scenario Outline: Customer login with invalid credentials
    Given Customer is on "Account" page
    When Customer enters "<usernameOrEmail>" in username field
    And Customer enters "<password>" in password field
    And Customer clicks the "LOG IN" button
    Then system should display the error <message>
    And Customer stays on the "Account" page

    Examples:
      | usernameOrEmail | password | message                                                                                                                   |
      | gabasave@       | 12345    | The username gabasave@ is not registered on this site. If you are unsure of your username, try your email address instead |