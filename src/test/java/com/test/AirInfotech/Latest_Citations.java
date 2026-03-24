package com.test.AirInfotech;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Latest_Citations {
	public static void main(String[] args) throws Exception {
	WebDriverManager.chromedriver().setup();	
    WebDriver driver=new ChromeDriver(); 
	Thread.sleep(1000);
	
	
	driver.get("https://airinfotech.in/login");
	Thread.sleep(1000);
	driver.findElement(By.name("email")).sendKeys("aasawarideshmukh34@gmail.com");

	Thread.sleep(1000);
	driver.findElement(By.name("password")).sendKeys("aasawarid");
	
	System.out.println( "Enter username and password successfully" );
	Thread.sleep(1000);

	driver.findElement(By.xpath("//*[@id=\"btnSearch\"]")).click();
	System.out.println("Successfully user is Logined");
	
	Thread.sleep(1000);

	 try {
         // Locate the div with the specific class
      WebElement divElement = driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div[2]/div[1]"));
		
         // Find all anchor elements (links) within the div
         List<WebElement> links = divElement.findElements(By.tagName("a"));

         // Extract and print the href attributes of each link
         for (WebElement link : links) {
             String url = link.getAttribute("href");
             System.out.println(url);
         }
     } catch (Exception e) {
         e.printStackTrace();
     } finally {
         // Close the browser after finishing the task
         //driver.quit();
     }
 }

	

}


