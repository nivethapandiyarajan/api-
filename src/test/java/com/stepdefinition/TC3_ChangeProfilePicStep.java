package com.stepdefinition;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.base.BaseClass;
import com.endpoints.Endpoints;
import com.pojo.ChangeProfilePic_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

/**
 * @Description Used to maintain the feature file change profile pic step scenario
 * @author Vinoth Kumar
 * @Date 26-sept-2022
 */

public class TC3_ChangeProfilePicStep extends BaseClass {
	
	Response response;

	/**
	 * @Description Used to maintain the add header and bearer authorization for
	 *              accessing change profile pic endpoint step
	 */
	
	@Given("User add header and bearer authorization for accessing change profile pic endpoint")
	public void user_add_header_and_bearer_authorization_for_accessing_change_profile_pic_endpoint() {
		
		List<Header> h = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + TC1_LoginStep.globalDatas.getLogtoken());
		Header h3 = new Header("Content-Type", "multipart/form-data");

		h.add(h1);
		h.add(h2);
		h.add(h3);

		Headers headers = new Headers(h);
		addHeaders(headers);

	}

	/**
	 * @Description Used to maintain the form data to change profile pic step
	 * @param profilePicFormData
	 * @throws FileNotFoundException
	 * @throws IOException
	 */
	
	@When("User add form data to change profile pic by using {string}")
	public void user_add_form_data_to_change_profile_pic_by_using(String profilePicFormData) throws FileNotFoundException, IOException {
		
		formData(profilePicFormData, new File(System.getProperty("user.dir") + getPropertiesFileValue("ProfilePicPath")));

	}
	
	/**
	 * @Description Used to send the request type for change profile pic endpoint step
	 * @param POST
	 */

	@When("User send {string} request for change profile pic endpoint")
	public void user_send_request_for_change_profile_pic_endpoint(String POST) {
		
		response = requestType(POST, Endpoints.CHANGEPROFILEPIC);
		
		int statusCode = getStatusCode(response);
		TC1_LoginStep.globalDatas.setStatuscode(statusCode);

	}

	/**
	 * @Description Used to maintain the change profile pic success message validation step
	 * @param expChangeProfilePicSuccesMsg
	 */
	
	@Then("User verify the change profile pic response message matches {string}")
	public void user_verify_the_change_profile_pic_response_message_matches(String expChangeProfilePicSuccesMsg) {

		ChangeProfilePic_Output_Pojo changeProfilePic_Output_Pojo = response.as(ChangeProfilePic_Output_Pojo.class);
		
		String message = changeProfilePic_Output_Pojo.getMessage();
		Assert.assertEquals("Verify Profile updated Success Message", expChangeProfilePicSuccesMsg, message);
		
	}

}
