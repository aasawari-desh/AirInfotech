package com.test.boss;

import java.util.concurrent.TimeUnit; 
import org.openqa.selenium.By; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.firefox.FirefoxDriver; 

public class FrameDemo2 {                                //Switching to Frame by Name or Id Attribute
public static void main(String[] args) 
{ 
 // Create a driver object for Firefox browser.
    WebDriver driver = new FirefoxDriver(); 

 // Maximize the web browser. 
    driver.manage().window().maximize(); 

 // Store the URL in a variable of type String. 
    String URL = "https://selenium08.blogspot.com/2019/11/selenium-iframe.html"; 

 // Call get() method and pass the URL as a parameter. 
    driver.get(URL); 

 // Wait for some time to load web page completely. 
    driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); 

 // Locate iframe and switch driver context to the first iframe by value of name attribute. 
    System.out.println("Switching to first frame from main web page"); 
    driver.switchTo().frame("iframe_a"); 
   
    driver.findElement(By.xpath("//input[@itemprop = 'query-input']")).sendKeys("Selenium Jobs"); 
    driver.findElement(By.xpath("//button[@class = 'wpb_button wpb_btn-inverse btn']")).click(); 

 // Switch to main web page from iframe by using defaultContent() method. 
    System.out.println("Switching to main web page from first frame"); 
    driver.switchTo().defaultContent(); 

 // Click on link text. 
    driver.findElement(By.xpath("//a[text() = 'Freshers Now']")).click(); 
    System.out.println("Clicked on link text successfully."); 
   
    driver.quit(); 
  } 
}
