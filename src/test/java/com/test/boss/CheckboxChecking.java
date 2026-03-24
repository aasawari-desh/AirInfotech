package com.test.boss;

import org.testng.annotations.Test; 
import java.util.concurrent.TimeUnit; 
import org.openqa.selenium.By; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.firefox.FirefoxDriver; 
import org.testng.Assert; 
import org.testng.annotations.AfterMethod; 
import org.testng.annotations.BeforeMethod; 

public class CheckboxChecking       //During test execution, checkboxes are selected or not, it can be verified using isSelected() command in assertTure. If the checkbox is selected, it will send a message “Checkbox is selected”, otherwise it fails the step and stop further execution of test. 
{
// Create a webdriver reference.
   WebDriver driver; 

   @BeforeMethod 
   public void setUp() 
   { 
	    driver = new FirefoxDriver(); 
	    driver.manage().window().maximize(); 
  
      String URL = "https://selenium08.blogspot.com/2019/07/check-box-and-radio-buttons.html"; 
      driver.get(URL); 
      driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); 
   } 
   @Test
   public void assertTure()
   { 
   // Locates checkbox "Red". 
      WebElement red = driver.findElement(By.xpath("//input[@value='red']")); 
      red.click(); 
 
      Assert.assertTrue(red.isSelected()); 
      System.out.println("Red checkbox is selected"); 
   } 
  @AfterMethod 
  public void afterMethod() 
  { 
     driver.close(); 
  } 
}