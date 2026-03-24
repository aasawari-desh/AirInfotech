package com.test.boss;

import java.util.concurrent.TimeUnit; 
import org.openqa.selenium.By; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.firefox.FirefoxDriver; 
import org.openqa.selenium.support.ui.Select; 

public class SelectByValueExample { 
public static void main(String[] args) 
{ 
 // Create a driver object of Firefox class by using reference of WebDriver.
    WebDriver driver = new FirefoxDriver(); 
    driver.manage().window().maximize(); 
    String URL = "https://selenium08.blogspot.com/2019/11/dropdown.html"; 
    driver.get(URL); 

 // Wait for some time to load the whole web page. 
    driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); 

 // Locate dropdown element on web page by By.xpath. 
    WebElement dropdown = driver.findElement(By.xpath("//select[@name='country']")); 

 // Create an object of Select class and pass the dropdown of type WebElement as an argument. 
    Select select = new Select(dropdown); 

 // Select the option "USA" by sending its value attribute. 
    select.selectByValue("US"); 
    System.out.println("Option is successfully selected"); 

 // Close the browser. 
    driver.close(); 
  } 
}
