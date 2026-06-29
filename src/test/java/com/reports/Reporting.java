package com.reports;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.base.BaseClass;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

/**
 * @Description Used to maintain the JVM Report generating method
 * @author Vinoth Kumar
 * @Date 25-sept-2022
 *
 */

public class Reporting extends BaseClass {
	
	/**
	 * @Description Used to maintain the JVM Report generate codes
	 * @param jsonFile
	 * @throws FileNotFoundException
	 * @throws IOException
	 */
	
	public static void generatesJvmReport(String jsonFile) throws FileNotFoundException, IOException {
		
		File file = new File (System.getProperty("user.dir")+getPropertiesFileValue("JVMReportPath"));
		
		Configuration config = new Configuration(file, "Adactin Hotel");
		
		config.addClassifications("Browser", "Chrome");
		config.addClassifications("Browser Version", "104");
		config.addClassifications("OS", "WIN10");
		config.addClassifications("Sprint", "10");
		
		List<String> jsonfile = new ArrayList<String>();
		jsonfile.add(jsonFile);
		
		ReportBuilder report = new ReportBuilder(jsonfile, config);
		
		report.generateReports();
		
	}

}
