package com.test.boss;

import java.time.Duration;
import java.util.concurrent.TimeUnit; 
import org.openqa.selenium.By; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.firefox.FirefoxDriver; 
import org.openqa.selenium.interactions.Actions; 

public class ClickAtCurrentLocation {                 //click at current location in selenium
public static void main(String[] args) 
{ 
 // Create a driver object of Firefox browser. 
    WebDriver driver = new FirefoxDriver(); 

 // Maximize the browser. 
    driver.manage().window().maximize(); 

 // Create a variable URL to store the URL of Google home page. 
 // Since the return type of URL is String, we will declare URL as String type. 
    String URL = "https://www.google.com"; 

 // Call get() method of WebDriver and pass URL as a parameter. 
    driver.get(URL); 

 // Wait for some time to load. 
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

 // Locate the element “Gmail” by By.xpath. 
    WebElement Gmail = driver.findElement(By.xpath("//a[text()='Gmail']")); 

 // Create an object of Actions class and pass reference variable driver as a parameter to its constructor. 
    Actions actions = new Actions(driver); 

 // Get the location and Coordinate (x, y) of WebElement “gmail”. Call getLocation(), getX(), and getY() methods to find the location and coordinate. 
    int getX = Gmail.getLocation().getX(); 
    System.out.println("X coordinate: " +getX); 
    int getY = Gmail.getLocation().getY(); 
    System.out.println("Y coordinate: " +getY); 

 // Call moveByOffset() method of Actions class to move the mouse cursor from initial position to given Offset. 
 // Pass the coordinates of x and y as parameters to moveByOffset() method. 
    actions.moveByOffset(getX+1, getY+1).click(); 
    actions.build().perform(); 
  
    System.out.println("Clicked Successfully on Gmail"); 
    driver.close(); 
  } 
}
