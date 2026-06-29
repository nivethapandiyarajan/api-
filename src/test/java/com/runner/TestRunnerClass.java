package com.runner;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import com.base.BaseClass;
import com.reports.Reporting;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

/**
 * @Description Used to maintain the Test Runner Methods
 * @author Vinoth Kumar
 * @Date 25-sept-2022
 *
 */

@RunWith(Cucumber.class)
@CucumberOptions(tags = (""), stepNotifications = true, plugin = { "pretty",
		"json:target/output.json" }, monochrome = true, dryRun = false, glue = "com.stepdefinition", features = "src\\test\\resources")
public class TestRunnerClass extends BaseClass {

	/**
	 * @Description Used to maintain the JVM Report generation codes
	 * @throws FileNotFoundException
	 * @throws IOException
	 */

	@AfterClass
	public static void report() throws FileNotFoundException, IOException {

		Reporting.generatesJvmReport(System.getProperty("user.dir") + getPropertiesFileValue("jsonReportPath"));

	}

}