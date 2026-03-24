package com.test.boss;

import java.util.ArrayList; 
import java.util.Iterator; 
import java.util.List; 
import java.util.concurrent.TimeUnit; 
import org.openqa.selenium.By; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.firefox.FirefoxDriver; 
import org.openqa.selenium.support.ui.Select; 

public class GetAllDropdownValue { 
public static void main(String[] args) 
{ 
    WebDriver driver = new FirefoxDriver(); 
    driver.manage().window().maximize(); 
    String URL = "https://selenium08.blogspot.com/2019/11/dropdown.html"; 
    driver.get(URL); 

 // Wait for some time to load the whole web page. 
    driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); 

 // Locate dropdown element on web page by By.xpath. 
    WebElement dropdown = driver.findElement(By.xpath("//select[@name='Month']")); 

 // Create an object of Select class and pass the dropdown of type WebElement as an argument. 
    Select select = new Select(dropdown); 

 // Call getOptions() method of select class to get all options available in the list. 
 // Since return type of getOptions method is a list of WebElements, 
 // therefore, we will store them by creating a variable getOptions of type List of WebElement. 
    List<WebElement> getOptions = select.getOptions(); 

// Create a list of generic type String to add all dropdown options in the list. 
   List<String> list = new ArrayList<String>(); 

// Use advanced for loop to add all options in the list. 
   for(WebElement element : getOptions) 
   { 
      list.add(element.getText()); // Here, getText() method of WebElement class has been used to add the text label of all the options in the list. 
   } 
   System.out.println(list); 

// We can also iterate list one by one by using iterator() method. 
// So, to iterate list, call iterator() method using reference variable list. Since the return type of iterator method is Iterator of generic type String, therefore, we will store it by using a variable itr of generic type String. 

// At the beginning, itr (cursor) will point to index just before the first element in the list. 
   Iterator<String> itr = list.iterator(); 

// Checking the next element availability using reference variable it. 
   while(itr.hasNext())
   { 
   // Moving cursor to next element using reference variable it. 
      String str = itr.next(); 
      System.out.println(str); 
   } 
   driver.close(); 
 } 
}