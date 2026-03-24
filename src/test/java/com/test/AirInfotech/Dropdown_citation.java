package com.test.AirInfotech;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Dropdown_citation {

		public String baseUrl="https://airinfotech.in/login";
		public WebDriver driver;
		
		@BeforeTest
		public void setup()
		{
			System.out.println("Before @Test executed");
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get(baseUrl);                  //used to open url
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));    //set timer as 40 also 
			
		}
		@Test(priority=1)
		public void loginTestWithValidCredentials()
		{
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("aasawarideshmukh34@gmail.com");
		driver.findElement(By.xpath("//input[@id='id_password']")).sendKeys("aasawarid");
		driver.findElement(By.xpath(" //button[@id='btnSearch']")).click();
		
		Select dropdown=new Select(driver.findElement(By.xpath("//div[@class='sep']")));
		List<WebElement>list=dropdown.getOptions();
		for(WebElement options:list){
			System.out.println(options.getText());
		}
		
		dropdown.selectByVisibleText("courts");
		}
	

}
