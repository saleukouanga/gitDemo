package stepDefinitions;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import org.junit.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import resources.APIResources;
import resources.TestDatabuild;

public class StepDefinition extends resources.Utils {
	ResponseSpecification resspec;
	RequestSpecification res;
	Response response;
	TestDatabuild data = new TestDatabuild();
	static String place_id;

	@Given("Add Place Payload with {string} {string} {string}")
	public void add_place_payload_with(String name, String language, String address) throws IOException {

		// Write code here that turns the phrase above into concrete actions

		// in this case we serialized to send to the request ( p)
		res = given().spec(requestSpecification()).body(data.addDataPayload(name, language, address));

	}

	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resource, String method) {

		// constructor will be called with value of resource

		APIResources resourceApi = APIResources.valueOf(resource);
		System.out.println(resourceApi.getResource());

		resspec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		if (method.equalsIgnoreCase("POST"))
			response = res.when().post(resourceApi.getResource());

		else if (method.equalsIgnoreCase("GET"))
			response = res.when().get(resourceApi.getResource());

	}

	@Then("the API call is succedd with status code {int}")
	public void the_api_call_is_succedd_with_status_code(Integer int1) {
		// Write code here that turns the phrase above into concrete actions
		Assert.assertEquals(response.getStatusCode(), 200);

	}

	@Then("{string} in response body is {string}")
	public void in_response_body_is(String keyValue, String ExpectedValues) {
		String resp = response.asString();

		Assert.assertEquals(getJsonPath(response, keyValue), ExpectedValues);

	}

	@Then("verify place_Id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedName, String resource) throws IOException {

		// request Spec
		place_id = getJsonPath(response, "place_id");

		res = given().spec(requestSpecification()).queryParam("place_id", place_id);
		user_calls_with_http_request(resource, "GET");

		String actualName = getJsonPath(response, "name");
		Assert.assertEquals(actualName, expectedName);

	}

	@Given("DeletePlace Payload")
	public void delete_place_payload() throws IOException {

		res = given().spec(requestSpecification()).body(data.deletePlacePayload(place_id));

	}

	@Then("the API call got success with status code {int}")
	public void the_api_call_got_success_with_status_code(Integer int1) {
		// Write code here that turns the phrase above into concrete actions

	}

	@Then("{string} is response body is {string}")
	public void is_response_body_is(String string, String string2) {
		// Write code here that turns the phrase above into concrete actions

	}

}
