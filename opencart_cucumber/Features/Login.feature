Feature: Login with Valid Credentials

  @sanity @regression
  Scenario: Successful Login with Valid Credentials
    Given the user navigates to login page
    When user enters email as "sai@1234gmail.com" and password as "sai@123"
    And the user clicks on the Login button
    Then the user should be redirected to the MyAccount Page
    
#@regression
  #Scenario Outline: Login Data Driven
    #Given the user navigates to login page
    #When user enters email as "<email>" and password as "<password>"
    #And the user clicks on the Login button
    #Then the user should be redirected to the MyAccount Page
#
    #Examples: 
      #| email                	    | password |
      #| sai@1234gmail.com					| sai@123  |
      #| sai@123gmail.com					| sai@123  |
      #| pavanol@gmail.com 	      | test123  |
      #| pavanoltraining@gmail.com | test@123 |

      
      
      
      