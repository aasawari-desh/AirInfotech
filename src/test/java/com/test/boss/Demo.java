package com.test.boss;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Demo {
WebDriver driver;

@BeforeMethod
	public void setup() {
		
		driver=new FirefoxDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
	}

@Test
public void T1() {
	WebElement searchBox =driver.findElement(By.id("APjFqb"));
	  // Enter search text
    searchBox.sendKeys("selenium");

    // Press Enter button of keyboard
    searchBox.sendKeys(Keys.RETURN);
	
	
}

}
