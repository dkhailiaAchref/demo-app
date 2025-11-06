@health-check
Feature: Health Check API

  Scenario: Get application health status
    When method GET
    And path '/health'
    Then status 200
    And match response == {
      status: '#string',
      service: '#string',
      timestamp: '#number'
    }
    And match response.status == 'UP'
