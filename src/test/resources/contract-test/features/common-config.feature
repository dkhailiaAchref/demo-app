@ignore
Feature: Common configuration and utilities for contract tests

  Background:
    * url 'http://localhost:8080'
    * def now = function() { return java.time.Instant.now().toString() }
    * def randomString = function() { return Math.random().toString(36).substring(2, 15) }
    
    # Common headers
    * header Accept = 'application/json'
    * header Content-Type = 'application/json'
