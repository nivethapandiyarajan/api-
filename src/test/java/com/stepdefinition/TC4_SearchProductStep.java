package com.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import com.base.BaseClass;
import com.endpoints.Endpoints;
import com.pojo.SearchProduct_Input_Pojo;
import com.pojo.SearchProduct_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import org.junit.Assert;

/**
 * @Description Used to maintain the feature file search product scenario
 * @author Vinoth Kumar
 * @Date 26-sept-2022
 */

public class TC4_SearchProductStep extends BaseClass {
	
	Response response;
	
	/**
	 *  @Description Used to maintain the add header to search product
	 */

	@Given("User add header to search product")
	public void user_add_header_to_search_product() {

		List<Header> h = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");

		h.add(h1);
		h.add(h2);

		Headers headers = new Headers(h);

		addHeaders(headers);

	}

	/**
	 * @Description Used to maintain the request body to search product
	 * @param product
	 */
	
	@When("User add request body for search product {string}")
	public void user_add_request_body_for_search_product(String product) {

		SearchProduct_Input_Pojo searchProduct = TC2_AddressStep.payload.searchProduct(product);

		addBody(searchProduct);

	}
	
	/**
	 * @Description Used to send the request type for search product endpoint step
	 * @param POST
	 */

	@When("And User send {string} request for search product endpoint")
	public void and_user_send_request_for_search_product_endpoint(String POST) {
		
		response = requestType(POST, Endpoints.SEARCHPRODUCT);
		
		int statusCode = getStatusCode(response);
		TC1_LoginStep.globalDatas.setStatuscode(statusCode);
	}

	/**
	 * @Description Used to maintain the search product success message validaation step
	 * @param expSearchProductSuccessMsg
	 */
	
	@Then("User verify the search product response message matches {string}")
	public void user_verify_the_search_product_response_message_matches(String expSearchProductSuccessMsg) {
		
		
		SearchProduct_Output_Pojo searchProduct_Output_Pojo = response.as(SearchProduct_Output_Pojo.class);
		
		String message = searchProduct_Output_Pojo.getMessage();
		
		Assert.assertEquals("Verify OK Message", expSearchProductSuccessMsg, message);
		

	}

}
