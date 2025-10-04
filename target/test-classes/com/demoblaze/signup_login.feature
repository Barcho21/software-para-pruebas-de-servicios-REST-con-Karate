Feature: Signup and Login tests for Demoblaze

  Scenario: Create a new user
    Given url baseUrl + '/signup'
    And request { username: 'newUser123', password: 'pass123' }
    When method post
    Then status 200

  Scenario: Login with correct credentials
    Given url baseUrl + '/login'
    And request { username: 'newUser123', password: 'pass123' }
    When method post
    Then status 200

  Scenario: Login with wrong credentials
    Given url baseUrl + '/login'
    And request { username: 'newUser123', password: 'wrongPass' }
    When method post
    Then status 200
    And match response != { result: 'success' }
