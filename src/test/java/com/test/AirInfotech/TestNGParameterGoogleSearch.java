package com.test.AirInfotech;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;

import org.testng.annotations.*;
public class TestNGParameterGoogleSearch {
	
	@Parameters({"keyword"})
	@Test
	public void googleSearch(String searchdata)
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("http://www.google.com");
		
		WebElement searchbox=driver.findElement(By.name("q"));
		searchbox.sendKeys("searchdata");
		
		Assert.assertEquals(searchdata, searchbox.getAttribute("value"));
		
	}
	
	
}
