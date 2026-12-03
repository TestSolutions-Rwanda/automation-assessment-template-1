Feature: Reset password


  Background:
    Given Customer is on the login page


    Scenario Outline: Customer to request a password reset
      When Customer clicks on Lost Your Password link
      And Customer enters "<emailOrUsername>"
      And Customer clicks on RESET PASSWORD button
      Then System displays the message "<expectedMessage>"

      Examples:
      |emailOrUsername|expectedMessage|
      |     Test250   |Password reset email has been sent.|