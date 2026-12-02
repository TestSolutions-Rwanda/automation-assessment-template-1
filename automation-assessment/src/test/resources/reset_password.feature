Feature: Reset password


  Background:
    Given Customer is on the account page




    @positive
    Scenario Outline: Customer to request a reset password

      When Customer clicks on Lost Your Password link
      And Customer enters "<emailOrUsername>"
      And Customer clicks on RESET PASSWORD button
      Then System displays a message "<expectedMessage>"


      Examples:

      |emailOrUsername|expectedMessage|
      |Test250        |Password reset email has been sent.|

