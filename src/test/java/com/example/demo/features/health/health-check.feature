Feature: Health Check API

  Background:
    * configure ssl = true
    * url 'http://localhost:8080/api'
    * def login = call read('classpath:com/example/demo/features/common/auth.feature@login')
    * def authToken = login.response.token
    * headers { Authorization: '#(authToken)' }

  Scenario: Check health endpoint with authentication
    When method GET '/health'
    Then status 200
    And match response.status == 'UP'
    And match response.components.db.status == 'UP'
    And match response.components.diskSpace.status == 'UP'
    And match response.components.ping.status == 'UP'
