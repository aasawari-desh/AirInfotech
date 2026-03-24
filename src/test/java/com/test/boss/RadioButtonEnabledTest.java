package com.test.boss;


import java.util.concurrent.TimeUnit; 
import org.openqa.selenium.By; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.firefox.FirefoxDriver; 

public class RadioButtonEnabledTest  { 
public static void main(String[] args) 
{ 
 // Declare WebDriver reference. 
    WebDriver driver; 
 // Create an object of FirefoxDriver class. 
       driver = new FirefoxDriver(); 

 // Maximize browser. 
    driver.manage().window().maximize(); 
     
    String URL = "https://selenium08.blogspot.com/2019/08/radio-buttons.html"; 
    driver.get(URL); driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); 

 // Locate the radio button "Green". 
    WebElement green = driver.findElement(By.xpath("//input[@name='green']")); 

 // Verify that the radio button "Green" is enabled and visible. 
    if(green.isEnabled() && green.isDisplayed()) 
    { 
     // Using System.out.println method, we will display a message 
     // that will indicate whether the verification was successful or not. 
        System.out.println("Radio button is enabled and visible"); 
    } 
    else { 
        System.out.println("Radio button is disabled and invisible"); 
    } 
 // Verify that the radio button is not selected before clicking on it. 
    if(!green.isSelected()) 
    { 
       green.click(); 
    // Verify that "Green" option has been selected. 
       if(green.isSelected()) 
       { 
      // Use System.out.println method to display a message
      // that will indicate whether verification is successful or not and the "Green" option has been selected or not. 
         System.out.println("'Green' option is selected"); 
       } 
     else { 
       System.out.println("Something is wrong, 'Green' option is not selected"); 
     } 
   } 
  driver.close(); 
 } 
}