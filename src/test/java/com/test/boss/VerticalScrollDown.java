package com.test.boss;

import org.openqa.selenium.JavascriptExecutor; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.firefox.FirefoxDriver; 

public class VerticalScrollDown {            //How to Scroll Down Web Page by Pixel in Selenium?
public static void main(String[] args) 
{ 
// Create a driver object. 
   WebDriver driver = new FirefoxDriver(); 

// Maximizing the window. 
   driver.manage().window().maximize(); 

// Launch the application. 
   String url = "https://www.yahoo.com"; 
   driver.get(url); 

// Create the JavaScriptExecutor interface object by type casting of WebDriver instance. 
   JavascriptExecutor js = (JavascriptExecutor)driver; 

// Call scrollBy() method of Javascript using window object with passing number of pixels as parameter values. 
// Call executeScript() method of JavascriptExecutor interface with passing window.scrollBy() as parameter value. 
      
   js.executeScript("window.scrollBy(0,1000)"); // It will scroll down the page by 1000 pixel vertical 
  } 
}