package com.fundtech.qa.ExtentReportListnerNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import junit.framework.Assert;

public class ExtentReporterListner1  {

	
	public static ExtentTest test;
	public static ExtentReports report;
	
	@BeforeMethod
	public static void startTest() 
	{
		report = new ExtentReports(System.getProperty("user.dir") + "\\test-output\\ExtentReportResult.html");
		
		test = report.startTest("TestingExtentReports");
		
		
		
	}
	
	
	
	@AfterMethod
	public void endtest() 
	{
		report.endTest(test);
		report.flush();
	}
	
}
