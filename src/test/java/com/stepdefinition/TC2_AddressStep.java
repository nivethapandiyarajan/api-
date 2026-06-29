package com.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.base.BaseClass;
import com.endpoints.Endpoints;
import com.global.GlobalDatas;
import com.payload.Payload;
import com.pojo.AddUserAddress_Input_Pojo;
import com.pojo.AddUserAddress_Output_Pojo;
import com.pojo.DeleteAddress_Input_Pojo;
import com.pojo.DeleteAddress_Output_Pojo;
import com.pojo.GetUserAddresses_Output_Pojo;
import com.pojo.UpdateUserAddress_Input_Pojo;
import com.pojo.UpdateUserAddress_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

/**
 * @Description Used to maintain the feature file address step scenarios
 * @author Vinoth Kumar
 * @Date 26-sept-2022
 */

public class TC2_AddressStep extends BaseClass {

	Response response;
	static String address_id;
  	static Payload payload = new Payload();

	/**
	 * @Description Used to maintain the add header and bearer authorization for
	 *              accessing address endpoint step
	 */
	@Given("User add header and bearer authorization for accessing address endpoint")
	public void user_add_header_and_bearer_authorization_for_accessing_address_endpoint() {

		List<Header> h = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + TC1_LoginStep.globalDatas.getLogtoken());
		Header h3 = new Header("Content-Type", "application/json");

		h.add(h1);
		h.add(h2);
		h.add(h3);

		Headers headers = new Headers(h);

		addHeaders(headers);

	}

	/**
	 * @Description Used to maintain the add request body for add new address step
	 * @param first_name
	 * @param last_name
	 * @param mobile
	 * @param apartment
	 * @param state
	 * @param city
	 * @param country
	 * @param zipcode
	 * @param address
	 * @param address_type
	 */

	@When("User add request body for add new address {string},{string},{string},{string}, {string},{string}, {string},{string},{string} and {string}")
	public void user_add_request_body_for_add_new_address_and(String first_name, String last_name, String mobile,
			String apartment, String state, String city, String country, String zipcode, String address,
			String address_type) {

		int stateValue = Integer.parseInt(state);

		int cityValue = Integer.parseInt(city);

		int countryValue = Integer.parseInt(country);

		AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = payload.addUserAddress(first_name, last_name, mobile,
				apartment, stateValue, cityValue, countryValue, zipcode, address, address_type);

		addBody(addUserAddress_Input_Pojo);

	}

	/**
	 * @Description Used to send the request type and add user address endpoint step
	 * @param POST
	 */

	@When("User send {string} request for add user address endpoint")
	public void user_send_request_for_add_user_address_endpoint(String POST) {

		response = requestType(POST, Endpoints.ADDUSERADDRESS);

		int statusCode = getStatusCode(response);
		TC1_LoginStep.globalDatas.setStatuscode(statusCode);

	}

	/**
	 * @Description Used to maintain the add user address success msg validation
	 *              step
	 * @param expAddAddressSuccessMsg
	 */

	@Then("User verify the add address response message matches {string}")
	public void user_verify_the_add_address_response_message_matches(String expAddAddressSuccessMsg) {

		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);

		String message = addUserAddress_Output_Pojo.getMessage();

		Assert.assertEquals("Verify Add User Address Success Message", expAddAddressSuccessMsg, message);

		int id = addUserAddress_Output_Pojo.getAddress_id();

		address_id = String.valueOf(id);

	}

	/**
	 * @Description Used to maintain the add request body for update new address
	 *              step
	 * @param first_name
	 * @param last_name
	 * @param mobile
	 * @param apartment
	 * @param state
	 * @param city
	 * @param country
	 * @param zipcode
	 * @param address
	 * @param address_type
	 */

	@When("User add request body to update address using {string},{string},{string},{string}, {string},{string}, {string},{string},{string} and {string}")
	public void user_add_request_body_to_update_address_using_and(String first_name, String last_name, String mobile,
			String apartment, String state, String city, String country, String zipcode, String address,
			String address_type) {

		int stateValue = Integer.parseInt(state);

		int cityValue = Integer.parseInt(city);

		int countryValue = Integer.parseInt(country);

		UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo = payload.updateUserAddress(address_id, first_name,
				last_name, mobile, apartment, stateValue, cityValue, countryValue, zipcode, address, address_type);

		addBody(updateUserAddress_Input_Pojo);

	}

	/**
	 * @Description Used to send the request type and update user address endpoint
	 *              step
	 * @param PUT
	 */

	@When("User send {string} request for update user address endpoint")
	public void user_send_request_for_update_user_address_endpoint(String PUT) {

		response = requestType(PUT, Endpoints.UPDATEUSERADDRESS);

		int statusCode = getStatusCode(response);
		TC1_LoginStep.globalDatas.setStatuscode(statusCode);

	}

	/**
	 * @Description Used to maintain the update user address success msg validation
	 *              step
	 * @param expUpdateAddressSuccessMsg
	 */

	@Then("User verify the update address response message matches {string}")
	public void user_verify_the_update_address_response_message_matches(String expUpdateAddressSuccessMsg) {

		UpdateUserAddress_Output_Pojo updateUserAddress_Output_Pojo = response.as(UpdateUserAddress_Output_Pojo.class);

		String message = updateUserAddress_Output_Pojo.getMessage();
		System.out.println(message);

		Assert.assertEquals("Verify Update User Address Success Message", expUpdateAddressSuccessMsg, message);

	}

	/**
	 * @Description Used to send the request type and get user address endpoint step
	 * @param GET
	 */

	@When("User send {string} request for get user address endpoint")
	public void user_send_request_for_get_user_address_endpoint(String GET) {

		response = requestType(GET, Endpoints.GETUSERADDRESS);

		int statusCode = getStatusCode(response);
		TC1_LoginStep.globalDatas.setStatuscode(statusCode);

	}

	/**
	 * @Description Used to maintain the get user address success msg validation
	 *              step
	 * @param expGetAddressSuccessMsg
	 */

	@Then("User verify the get address response message matches {string}")
	public void user_verify_the_get_address_response_message_matches(String expGetAddressSuccessMsg) {

		GetUserAddresses_Output_Pojo getUserAddresses_Output_Pojo = response.as(GetUserAddresses_Output_Pojo.class);

		String getMessage = getUserAddresses_Output_Pojo.getMessage();
		Assert.assertEquals("Verify Get User Address Success Message", expGetAddressSuccessMsg, getMessage);

	}

	/**
	 * @Description Used to maintain add request body for address id step
	 */

	@When("User add request body for address id")
	public void user_add_request_body_for_address_id() {

		DeleteAddress_Input_Pojo deleteAddress_Input_Pojo = payload.deleteUserAddress(address_id);

		addBody(deleteAddress_Input_Pojo);

	}

	/**
	 * @Description Used to send the request type and delete user address endpoint
	 *              step
	 * @param DELETE
	 */

	@When("User send {string} request for delete user address endpoint")
	public void user_send_request_for_delete_user_address_endpoint(String DELETE) {

		response = requestType(DELETE, Endpoints.DELETEUSERADDRESS);

		int statusCode = getStatusCode(response);
		TC1_LoginStep.globalDatas.setStatuscode(statusCode);

	}

	/**
	 * @Description Used to maintain the delete user address success msg validation
	 *              step
	 * @param expDeleteAddressSuccessMsg
	 */

	@Then("User verify the delete address response message matches {string}")
	public void user_verify_the_delete_address_response_message_matches(String expDeleteAddressSuccessMsg) {

		DeleteAddress_Output_Pojo deleteAddress_Output_Pojo = response.as(DeleteAddress_Output_Pojo.class);

		String message = deleteAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verify Delete User Address Success Message", expDeleteAddressSuccessMsg, message);

	}

}
