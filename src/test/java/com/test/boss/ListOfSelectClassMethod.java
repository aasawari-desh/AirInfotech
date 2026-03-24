package com.test.boss;
import org.openqa.selenium.By; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.firefox.FirefoxDriver; 
import org.openqa.selenium.support.ui.Select; 

public class ListOfSelectClassMethod { 
public static void main(String[] args) 
{ 
 // Create an object of firefox driver class. 
    WebDriver driver = new FirefoxDriver(); 
    WebElement element = driver.findElement(By.xpath("//select[@name='country']")); 
    Select select = new Select(element); 
    select.selectByValue("AR"); // Argentina will get selected.
    
    select.selectByIndex(3); // It will select Algeria.
    
    select.selectByVisibleText("Albania"); // Albania will get selected.
    
    select.deselectByIndex(3);
    
    select.deselectByValue("5"); // It will deselct the option from the list.
    
    select.deselectByVisibleText("Albania");
    
/*    select.getFirstSelectedOption().getText();
    System.out.println(select.getFirstSelectedOption().getText());           */
    
 //   getAllSelectedOptions() : List<WebElement>                 //This method is used to get all selected options in the dropdown list
  } 
}