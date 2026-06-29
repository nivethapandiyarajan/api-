@Address
Feature: Address Module API Automation

  Scenario Outline: Verify add user address to the application through api
    Given User add header and bearer authorization for accessing address endpoint
    When User add request body for add new address "<first_name>","<last_name>","<mobile>","<apartment>", "<state>","<city>", "<country>","<zipcode>","<address>" and "<address_type>"
    And User send "POST" request for add user address endpoint
    Then User verify the status code is 200
    And User verify the add address response message matches "Address added successfully"

    Examples: 
      | first_name | last_name | mobile     | apartment | state | city | country | zipcode | address | address_type |
      | Vinoth     | Kumar     | 8056303459 | Prince    |   123 |   33 |      12 |  600081 | Chennai | Home         |

  Scenario Outline: Verify update user address to the application through api
    Given User add header and bearer authorization for accessing address endpoint
    When User add request body to update address using "<first_name>","<last_name>","<mobile>","<apartment>", "<state>","<city>", "<country>","<zipcode>","<address>" and "<address_type>"
    And User send "PUT" request for update user address endpoint
    Then User verify the status code is 200
    And User verify the update address response message matches "Address updated successfully"

    Examples: 
      | first_name | last_name | mobile     | apartment | state | city | country | zipcode | address | address_type |
      | Vinoth     | Kumar     | 8056303459 | Prince    |   123 |   33 |      12 |  600081 | Chennai | Home         |

  Scenario: Verify get user address to the application through api
    Given User add header and bearer authorization for accessing address endpoint
    When User send "GET" request for get user address endpoint
    Then User verify the status code is 200
    And User verify the get address response message matches "OK"

  Scenario: Verify delete user address to the application through api
    Given User add header and bearer authorization for accessing address endpoint
    When User add request body for address id
    And User send "DELETE" request for delete user address endpoint
    Then User verify the status code is 200
    And User verify the delete address response message matches "Address deleted successfully"
