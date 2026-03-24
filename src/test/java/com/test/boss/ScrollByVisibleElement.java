package com.test.boss;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.firefox.FirefoxDriver; 

public class ScrollByVisibleElement {                //How to Scroll Down Web Page by Visibility of Element?
public static void main(String[] args) 
{ 
// Create a driver object. 
   WebDriver driver = new FirefoxDriver(); 

// Maximizing the window. 
   driver.manage().window().maximize(); 

// Launch the application. 
   String URL = "https://selenium08.blogspot.com/2020/02/vertical-scroll.html"; 
   driver.get(URL); 

// Locate web element "Health" by By.xpath. 
   WebElement element = driver.findElement(By.xpath("//a[text() = 'Health']")); 

// Create the JavaScriptExecutor interface object by Type casting of WebDriver instance. 
   JavascriptExecutor js = (JavascriptExecutor)driver; 

// Call scrollIntoView() method of Javascript using magic variable arguments[0]. 
// Call executeScript() method JavascriptExecutor interface with passing arguments[0].scrollIntoView() as parameter values. 
    
   js.executeScript("arguments[0].scrollIntoView();", element); // It will scroll down the page by visibility of element "Health". 
  } 
}