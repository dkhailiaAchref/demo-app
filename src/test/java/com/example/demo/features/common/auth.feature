@auth
Feature: Authentication API

  Background:
    * configure ssl = true
    * url 'http://localhost:8080/api/v1/auth'

  @login
  Scenario: Login with valid credentials
    Given request { username: 'admin', password: 'admin' }
    When method POST '/signin'
    Then status 200
    And match response.token != null
    And match response.type == 'Bearer'
