package com.test.AirInfotech;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.*;
import java.time.Duration;
import java.util.List;

public class V1 {
    public static void main(String[] args) throws InterruptedException {
        
        // Login instance
        For_Single_UserLogin login = new For_Single_UserLogin();
        WebDriver driver = login.login();
        System.out.println("Title: " + driver.getTitle());
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Navigate to the citation search page
        driver.navigate().to("https://airinfotech.in/indexes/citation");
        Thread.sleep(2000);
        System.out.println("Clicked on citation search module");

        // Click on the input field to display journals
        WebElement journalDropdown = driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[1]/div/div/div[1]/input"));
        journalDropdown.click();
        Thread.sleep(2000);

        // Locate the journal list elements
        List<WebElement> journals = driver.findElements(By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[1]/div/div/div[2]"));
        
        if (journals.isEmpty()) {
            System.out.println("No journals found!");
            driver.quit();
            return;
        }
        
        journals.stream().forEach(jou ->{
        	jou.click();
        	
        
        	 WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        	

       	             WebElement courtDropdown = driver.findElement(By.xpath("//div[@class='ui-select-choices ui-select-dropdown selectize-dropdown single ng-scope']"));
       	             courtDropdown.click();
       	             try {
						Thread.sleep(2000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
        	 
        	   List<WebElement> courts = driver.findElements(By.xpath("//div[@class='ui-select-choices ui-select-dropdown selectize-dropdown single ng-scope']"));
       	             
        	   if(courts ==null || courts.size()<0) {
        		   WebElement submit = driver.findElement(By.xpath("//*[@id=\"btnSearch\"]"));
        		   submit.click();
        	   }
        	   else {
        		   
        		   courts.stream().forEach(cou ->{
        			   cou.click();
        			   try {
						Thread.sleep(5000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
        			   WebElement submit = driver.findElement(By.xpath("//*[@id=\"btnSearch\"]"));
            		   submit.click();
        			   
        		   });
        	   }
        	
        });
        
        
        // Print all journal names
//        System.out.println("List of Journals:");
//        for (WebElement journal : journals) {
//            System.out.println(journal.getText());
//        }
//        
//            // Iterate through each journal
//        for (WebElement journal : journals) {
//            String journalName = journal.getText();
//           System.out.println("Selected Journal: " + journalName);
//            journal.click();
//            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//            // Retrieve and print the list of available courts
//            WebElement courtDropdown = driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[2]/div/div/div[1]/input"));
//            courtDropdown.click();
//            Thread.sleep(2000);
//
//            List<WebElement> courts = driver.findElements(By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[2]/div/div/div[2]/div"));
//            
//         // Print all courts names
//            System.out.println("List of courts:");
//            for (WebElement court : courts) {
//                System.out.println(court.getText());
//            }
//            
//            for (WebElement court : courts) {
//            	String courtName = court.getText();
//            	System.out.println("select first court :"+courtName);
//            	court.click();
//            	
//            	
//            }
//            
//            
//            
//            
//            
//            
//            
//           }
//            courtDropdown.click(); // Close the dropdown
//            WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//            // Retrieve and print the list of available years
//            WebElement yearDropdown = driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[3]/div/div/div[1]/input"));
//            yearDropdown.click();
//            Thread.sleep(2000);
//
//            List<WebElement> years = driver.findElements(By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[3]/div/div/div[2]/div"));
//            System.out.println("List of Years for " + journalName + ":");
//            for (WebElement year : years) {
//                System.out.println(year.getText());
//            }
//            yearDropdown.click(); // Close the dropdown
//
//            // Reopen journal dropdown for the next iteration
//            journalDropdown.click();
//            Thread.sleep(2000);
//        }
//
//        // Close the driver
//        driver.quit();
    }
}
