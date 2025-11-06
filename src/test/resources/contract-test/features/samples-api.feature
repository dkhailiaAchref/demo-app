@samples-api
Feature: Samples API

  Background:
    * call read('classpath:contract-test/features/common-config.feature')
    * def sampleId = ''
    * def sampleName = 'Test Sample ' + randomString()
    * def sampleDescription = 'Test Description ' + randomString()

  Scenario: Create a new sample
    Given request { name: '#(sampleName)', description: '#(sampleDescription)' }
    When method POST
    And path '/api/samples'
    Then status 201
    And match response == {
      id: '#number',
      name: '#(sampleName)',
      description: '#(sampleDescription)',
      createdAt: '#string',
      updatedAt: '#string'
    }
    And def sampleId = response.id

  Scenario: Get all samples
    When method GET
    And path '/api/samples'
    Then status 200
    And match each response == {
      id: '#number',
      name: '#string',
      description: '#string',
      createdAt: '#string',
      updatedAt: '#string'
    }

  @get-by-id
  Scenario: Get sample by ID
    * def sampleId = (sampleId ? sampleId : 1)
    When method GET
    And path '/api/samples/' + sampleId
    Then status 200
    And match response == {
      id: '#number',
      name: '#string',
      description: '#string',
      createdAt: '#string',
      updatedAt: '#string'
    }

  @delete
  Scenario: Delete a sample
    * def sampleId = (sampleId ? sampleId : 1)
    When method DELETE
    And path '/api/samples/' + sampleId
    Then status 204

  Scenario: Get non-existent sample (404)
    When method GET
    And path '/api/samples/999999'
    Then status 404

  Scenario: Create sample with invalid data (400)
    Given request {}
    When method POST
    And path '/api/samples'
    Then status 400
