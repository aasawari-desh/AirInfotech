package com.test.AirInfotech;


import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

	public class PLR {
		public static void main(String[] args) throws InterruptedException {
			//continuation of login for session closed
			For_Single_UserLogin login = new For_Single_UserLogin();
		    WebDriver driver = login.login();
		    
		    ArrayList<String> urls = new  ArrayList<String>();
		    
		    try {
		         // Locate the div with the specific class
				 //take xpath of <div class="col-sm-12 col-md-5 col-lg-5 col-xs-12">==$
		         WebElement divElement = driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div[2]/div[3]"));  
		    
		         // Find all anchor elements (links) within the div
		         List<WebElement> links = divElement.findElements(By.tagName("a"));

		         // Extract and print the href attributes of each link
		         for (WebElement link : links) {
		             String url = link.getAttribute("href");
		             System.out.println(url);
		             urls.add(url);
		         }
		     } catch (Exception e) {
		         e.printStackTrace();
		     } finally {
		         // Close the browser after finishing the task
		        // driver.quit();
		     }
		    // Iterate through the list of URLs and open each one
	        for (String url : urls) {
	            driver.get(url);
	            Thread.sleep(5000); // Adjust the sleep time as per your requirement
	            driver.navigate().back();
	            Thread.sleep(3000); // Wait for the previous page to load
	        }

		 }

			

		}
