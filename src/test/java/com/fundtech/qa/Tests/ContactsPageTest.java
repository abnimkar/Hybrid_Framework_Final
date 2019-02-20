package com.fundtech.qa.Tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.fundtech.qa.Base.TestBase;
import com.fundtech.qa.Pages.ContactsPage;
import com.fundtech.qa.Pages.HomePage;
import com.fundtech.qa.Pages.LoginPage;
import com.fundtech.qa.Utils.TestUtil;

public class ContactsPageTest extends TestBase{

	LoginPage loginpage;
	HomePage homepage;
	TestUtil testutil;
	ContactsPage contactpage;
	String sheetname= "contacts";
	
	public ContactsPageTest()
	{
		super();
	}
	
	@BeforeMethod
	public void setup()
	{
		initialization();
		testutil = new TestUtil();
		loginpage = new LoginPage();
		contactpage = new ContactsPage();
		homepage = loginpage.login(prop.getProperty("Username"),prop.getProperty("Password"));
		
		testutil.switchToFrame();
		contactpage = homepage.clickonContactsLink();
		
	}
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	
	@Test(priority=1)
	public void verifyContactsPageLabel()
	{
		Assert.assertTrue(contactpage.verifyContactLabel(), "contact label is missing on the page");
	}
	
	@Test(priority=2)
	public void selectConatactTest()
	{
		contactpage.selectContact("aaa ccc");
		
		
	}
	
	@Test(priority=3)
	public void selectMulipleContactTest() throws InterruptedException
	{
		//contactpage.selectContact("aaa ccc");
		
		//contactpage.selectContact("F_Name L_Name");
		
		contactpage.selectMultipleContact_Checkbox("aaa ccc");
		contactpage.selectMultipleContact_Checkbox("F_Name L_Name");
		
	}
	
	@Test(priority=4,dataProvider="getCRMTestData")
	public void validateCreateNewContact(String title,String firstname,String lastname,String company)
	{
		homepage.clickonNewContactlink();
		contactpage.createNewContact(title, firstname, lastname, company);
	}
	
	@DataProvider
	public Object[][] getCRMTestData()
	{
		Object data[][] = TestUtil.getTestData(sheetname);
		return data;
	}
}
