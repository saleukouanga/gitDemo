
Feature: Validating Place API's
@AddPlace @regression
Scenario Outline: Verify if place is being Succesfully added using AddPlaceAPI
	Given  Add Place Payload with "<name>" "<language>" "<address>" 
	When user calls "AddPlaceAPI" with "Post" http request
	Then the API call is succedd with status code 200
	And  "status" in response body is "OK"  
	And "scope" in response body is "APP"
	And  verify place_Id created maps to "<name>" using "getPlaceAPI"
	
Examples:
	|name    | language| address|
	|AAhouse | English | World cross Center|  
#	|BBhouse | Spanish | Sea cross Center|

@DeletePlace @regression
Scenario:Verify if Delete Place functionality is working

	Given  DeletePlace Payload
	When user calls "deletePlaceAPI" with "POST" http request
	Then the API call got success with status code 200
	And "status" is response body is "OK"
	