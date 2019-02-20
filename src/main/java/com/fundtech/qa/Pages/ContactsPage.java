package com.fundtech.qa.Pages;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.Select;

import com.fundtech.qa.Base.TestBase;

public class ContactsPage extends TestBase {

	@FindBy(xpath="//td[contains(text(),'Contacts')]")
	WebElement contactslabel;
	
	@FindBy(id="first_name")
	WebElement firstname;
	
	@FindBy(id="surname")
	WebElement lastname;
	
	@FindBy(name="client_lookup")
	WebElement company;
	
	@FindBy(xpath="//input[@type='submit' and @value='Save']")
	WebElement savebtn;
	
	public ContactsPage()
	{
		PageFactory.initElements(driver, this);
		
		PageFactory.initElements(factory, this);
		
	}
	
	AjaxElementLocatorFactory factory = new AjaxElementLocatorFactory(driver,100);
	
	
	
	
	public boolean verifyContactLabel()
	{
		return contactslabel.isDisplayed();
	}
	
	public void selectContact(String name)
	{
		driver.findElement(By.xpath("//a[contains(text(),'"+name+"')]/parent::*/preceding-sibling::*/child::*")).click();
	}
	
	public void createNewContact(String title,String ftname,String ltname,String comp)
	{
		Select sel = new Select(driver.findElement(By.name("title")));
		sel.selectByVisibleText(title);
		
		firstname.sendKeys(ftname);
		lastname.sendKeys(ltname);
		company.sendKeys(comp);
		//savebtn.click();
	}
	
	public void selectMultipleContact_Checkbox(String Name) throws InterruptedException
	{
        List<WebElement> all_pages = driver.findElements(By.xpath("//form[@id='vContactsForm']/descendant::div[1]/a"));
		
		Iterator<WebElement> pageiterator = all_pages.iterator();
		
		while(pageiterator.hasNext())
		{
			
			
			WebElement element= driver.findElement(By.xpath("//a[contains(text(),'"+Name+"')]/parent::*/preceding-sibling::*/child::*"));
			
			
			if(element.isDisplayed())
			{	
				element.click();
                
	            break;
			}
			
			else if(!element.isDisplayed())
			{
                
				WebElement pageelement = pageiterator.next();
				pageelement.click();
				
				element.click();
	            break;
			}
			
			
			
			
			
		}
	}
	
	
}
