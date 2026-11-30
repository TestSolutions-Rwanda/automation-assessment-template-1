Feature:

 Scenario Outline: Customer to  Login 
    Given customer is on the login page 
    When customer enters the login credentials <username> <password> 
    Then customer is taken to dashboard with their names displayed

    Examples:
    |       username    |           password         |
    | steven            | password123                |