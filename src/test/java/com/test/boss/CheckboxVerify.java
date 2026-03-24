package com.test.boss;


import java.util.concurrent.TimeUnit; 
import org.openqa.selenium.By; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.firefox.FirefoxDriver; 

public class CheckboxVerify {                   //without using testng we will use if-else statement instead of assertTure.
public static void main(String[] args) 
{ 
   WebDriver driver; 
       driver = new FirefoxDriver(); 
   driver.manage().window().maximize(); 
 
   String URL = "https://selenium08.blogspot.com/2019/07/check-box-and-radio-buttons.html"; 
    driver.get(URL); 
   driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); 

   WebElement red = driver.findElement(By.xpath("//input[@value='red']")); 
    red.click(); 

   if(red.isSelected())
   { 
      System.out.println("Red checkbox is selected"); 
   } 
   else 
   {
      System.out.println("Something went wrong"); 
   } 
   driver.close(); 
 } 
}