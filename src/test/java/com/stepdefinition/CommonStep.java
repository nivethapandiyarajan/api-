package com.stepdefinition;

import org.junit.Assert;

import com.global.GlobalDatas;

import io.cucumber.java.en.Then;

/**
 * @Description Used to maintain the feature file common steps methods
 * @author Vinoth Kumar
 * @Date 26-ssept-2022
 *
 */

public class CommonStep {

	
	/**
	 * @Description Used to maintain the status code valiadtion step
	 * @param expStatusCode
	 */

	@Then("User verify the status code is {int}")
	public void user_verify_the_status_code_is(int expStatusCode) {

		Assert.assertEquals("verify status code", expStatusCode, TC1_LoginStep.globalDatas.getStatuscode());

	}

}
