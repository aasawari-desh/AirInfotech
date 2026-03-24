package com.test.boss;

import java.util.concurrent.TimeUnit; 
import org.openqa.selenium.JavascriptExecutor; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.firefox.FirefoxDriver; 

public class SleepTest {                              //How to Perform Sleep in Browser using JavaScriptExecutor?

public static void main(String[] args) 
{ 
   WebDriver driver = new FirefoxDriver(); 
   driver.manage().window().maximize(); 
   
   driver.get("https://selenium08.blogspot.com/"); 
   driver.manage().timeouts().setScriptTimeout(20, TimeUnit.SECONDS); 

   JavascriptExecutor js = (JavascriptExecutor)driver; 

// Declare and set the start time. 
   long start_time = System.currentTimeMillis(); 
   System.out.println("Start_time: " +start_time); 

// Call executeAsyncScript() method of JavascriptExecutor to wait for 5 seconds. 
   js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 5000);"); 
   
   long current_time = System.currentTimeMillis(); 
   System.out.println("Current_time: " +current_time); 

// Get the difference (current time - startTime) of times. 
   System.out.println("Passed time: " + (current_time - start_time)); 
  } 
}