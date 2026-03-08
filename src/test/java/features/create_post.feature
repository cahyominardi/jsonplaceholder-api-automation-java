Feature: API Post Creation

  Scenario: Create a new post and validate response
    Given Send a POST request to post endpoint
    When The post endpoint return 201
    Then The response body should match the sent data
