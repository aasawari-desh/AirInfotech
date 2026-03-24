package com.test.boss;


import org.openqa.selenium.By; 
import org.openqa.selenium.JavascriptExecutor; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.firefox.FirefoxDriver; 

public class ScrollHorizontal {                          //How to Scroll Webpage Horizontal?

public static void main(String[] args) 
{ 
// Create a web driver object. 
   WebDriver driver = new FirefoxDriver(); 

// Maximizing the window. 
   driver.manage().window().maximize(); 

// Launch the application. 
   String url = "https://selenium08.blogspot.com/2020/02/horizontal-scroll.html"; 
   driver.get(url); 
   WebElement element = driver.findElement(By.xpath("//a[text() = 'Relationship']")); 

// Create the JavascriptExecutor interface object by type casting of WebDriver instance. 
   JavascriptExecutor js = (JavascriptExecutor)driver; 

// Call scrollIntoView() method of Javascript using arguments[0]. 
   js.executeScript("arguments[0].scrollIntoView();", element); 
  } 
}
