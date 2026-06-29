package com.stepdefinition;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.Assert;

import com.base.BaseClass;
import com.endpoints.Endpoints;
import com.global.GlobalDatas;
import com.pojo.Login_Output_pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

/**
 * @Description Used to maintain the feature file login step scenario
 * @author Vinoth Kumar
 * @Date 26-sept-2022
 */

public class TC1_LoginStep extends BaseClass {
	
	Response response;
	
	static String logtoken;	
	
	static GlobalDatas globalDatas = new GlobalDatas();
	
	/**
	 * @Description Used to maintain the add header step
	 */
	
	@Given("User add header")
	public void user_add_header() {
		
		addHeader("accept", "application/json");

	}
	
	/**
	 * @throws IOException 
	 * @throws FileNotFoundException 
	 * @Description Used to maintain the basic authentication for login step
	 */
	
	@When("User add basic authentication for login")
	public void user_add_basic_authentication_for_login() throws FileNotFoundException, IOException {
		
		basicAuth(getPropertiesFileValue("username"), getPropertiesFileValue("password"));

	}
	
	/**
	 * @Description Used to send the request type and login endpoint step
	 * @param POST
	 */
	
	@When("User send {string} request for login endpoint")
	public void user_send_request_for_login_endpoint(String POST) {
		
		response = requestType(POST, Endpoints.POSTMANBASICAUTHLOGIN);
		
		int statusCode = getStatusCode(response);
		globalDatas.setStatuscode(statusCode);
		
	}
	
	/**
	 * @Description Used to maintain the feature file first_name valiadtion step
	 * @param expFirstName
	 */

	@Then("User verify the login response body first_name as {string} and get the logtoken saved")
	public void user_verify_the_login_response_body_first_name_as_and_get_the_logtoken_saved(String expFirstName) {

		Login_Output_pojo login_Output_pojo = response.as(Login_Output_pojo.class);
		
		String first_name = login_Output_pojo.getData().getFirst_name();
		Assert.assertEquals("Verify first name in login endpoint", expFirstName,first_name);
		
		logtoken = login_Output_pojo.getData().getLogtoken();
		globalDatas.setLogtoken(logtoken);
		
	}
	
}
