package com.fundtech.qa.Base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.events.EventFiringWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fundtech.qa.Utils.TestUtil;
import com.fundtech.qa.Utils.WebEventListner;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

public class TestBase {

	public static WebDriver driver;
	public static Properties prop;
	public static EventFiringWebDriver edriver;
	public static WebEventListner eventlistner;
	public static ExtentTest test;
	public static ExtentReports report;
	
	public TestBase()
	{
		
		try 
		{
			prop = new Properties();
			FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\com\\fundtech\\qa\\Config\\Config.properties");
		    prop.load(fis);
			
		} 
		catch (IOException e) 
		{
				
				e.printStackTrace();
			
		}
		
	}
	
	public static void initialization()
	{
		String browsername = prop.getProperty("Browser");
		
		if(browsername.equals("chrome"))
		{
			System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+ "\\All_Drivers\\chromedriver.exe");
			driver = new ChromeDriver();
		}
		
		else if(browsername.equals("FF"))
		{
			System.setProperty("webdriver.gecko.driver", System.getProperty("user.dir")+"\\All_Drivers\\geckodriver.exe");
		    driver = new FirefoxDriver();
		
		}
		
		else if(browsername.equals("IE"))
		{
			System.setProperty("webdriver.ie.driver", System.getProperty("user.dir")+ "\\All_Drivers\\geckodriver.exe");
		    driver = new InternetExplorerDriver();
		
		}
		
		edriver = new EventFiringWebDriver(driver); 
		// now create object of EventListnerHandler to register it with EventFiringWebDriver
		eventlistner = new WebEventListner();
		edriver.register(eventlistner);
		driver=edriver;
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(TestUtil.PAGELOAD_TIMEOUT, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(TestUtil.IMPLICIT_WAIT, TimeUnit.SECONDS);
		driver.get(prop.getProperty("URL"));
		
	}
	
	
	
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
