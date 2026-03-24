package com.test.boss;

import java.io.File; 
import java.io.IOException; 
import org.apache.commons.io.FileUtils; 
import org.openqa.selenium.By; 
import org.openqa.selenium.OutputType; 
import org.openqa.selenium.TakesScreenshot; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.firefox.FirefoxDriver; 
import org.testng.annotations.Test; 

public class CaptureScreenshot {                      //Steps to Take Screenshot using Selenium WebDriver
@Test 
public void takeScreenshot() throws IOException 
{ 
// Create an object of FirefoxDriver class. 
   WebDriver driver = new FirefoxDriver(); 

// Maximizing the browser windows. 
   driver.manage().window().maximize(); 

   String URL = "https://www.facebook.com"; 
   driver.get(URL); 

   WebElement element = driver.findElement(By.xpath("//input[@name='email']")); 
   element.sendKeys("Deepak");

// Convert a web driver object into TakeScreenshot. 
   TakesScreenshot ts = (TakesScreenshot)driver; 

// Call getScreenshotAs() method to create image file. 
   File scrFile = ts.getScreenshotAs(OutputType.FILE); 

// Create an object of the file to move the image file to the new destination and pass the file path as an argument. 
   File desFile = new File("./Screenshots/facebook.png"); 

// Call copyFile() method to save the file at the destination. 
   FileUtils.copyFile(scrFile, desFile); 
   System.out.println("Taking Screenshots"); 

// Close the browser.
   driver.close(); 
 } 
}

