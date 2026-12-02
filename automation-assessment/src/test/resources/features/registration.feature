Feature: Registration

  Scenario Outline: A customer to create their account using valid credentials
    Given I'm on the account page
    When I type my username "<username>" in the username field
    And I type my email address "<email>" in the email field
    And I type my password "<password>" in the password field
    And I click on register button
    Then I should be able to login successfully
    Examples:
    | username | email | password |
    | mugisha | mugisha@gmail.com | mugisha123|