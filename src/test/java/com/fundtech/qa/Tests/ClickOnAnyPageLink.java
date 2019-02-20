package com.fundtech.qa.Tests;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ClickOnAnyPageLink {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"//All_Drivers//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://freecrm.com");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.findElement(By.name("username")).sendKeys("naveenk");
		driver.findElement(By.name("password")).sendKeys("test@123");
		driver.findElement(By.xpath("//input[@type='submit' and @value='Login']")).click();
		driver.switchTo().frame("mainpanel");
		driver.findElement(By.xpath("//a[contains(text(),'Contacts')]")).click();

		Thread.sleep(5000);
		
		List<WebElement> all_pages = driver.findElements(By.xpath("//form[@id='vContactsForm']/descendant::div[1]/a"));
		
		int sizeosallpages = all_pages.size();
		
		for(int i=2;i<=sizeosallpages;i++)
		{
			
			driver.findElement(By.xpath("//form[@id='vContactsForm']/descendant::div[1]/a["+i+"]")).click();
			Thread.sleep(3000);
		   
			
			
			if(driver.getPageSource().contains("nnn jhjhjk"))
			{
				
				driver.findElement(By.xpath("//a[contains(text(),'nnn jhjhjk')]/parent::*/preceding-sibling::*/child::*")).click();
				Thread.sleep(3000);
				break;
			}
			
			
		}
			
		
		
		
		
		driver.close();
	}

}
