package com.test.AirInfotech;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LatestCitationListOpen_1by1 {
    public static void main(String[] args) throws Exception {
        WebDriverManager.chromedriver().setup();	
        WebDriver driver = new ChromeDriver(); 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        List<String> urls = new ArrayList<>();
       
        driver.get("https://airinfotech.in/login");
        Thread.sleep(1000);
        driver.findElement(By.name("email")).sendKeys("aasawarideshmukh34@gmail.com");

        Thread.sleep(1000);
        driver.findElement(By.name("password")).sendKeys("aasawari1");

        System.out.println("Enter username and password successfully");
        Thread.sleep(1000);

        driver.findElement(By.xpath("//*[@id=\"btnSearch\"]")).click();
        System.out.println("Successfully user is Logged in");
        
        // Latest AIR online citations 
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"content-wrapper\"]/div[2]/div[1]")));

     //  all URLs for Latest AIR online citations
          try {
            // Locate the div with the specific class
            WebElement divElement = driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div[2]/div[1]"));
            List<WebElement> links = divElement.findElements(By.tagName("a")); //all anchor elements (links) within the div

             for (WebElement link : links) {				// Extract and print the href attributes of each link
                String url = link.getAttribute("href");
                if (url != null && !url.trim().isEmpty()) {  // Filter out empty or null URLs
                    urls.add(url);
                    System.out.println("Found URL: " + url);    
                }
             }

        } catch (Exception e) {
            e.printStackTrace();
        }
       //Visit each URL, display the judgement, and return to the list
          for (String url : urls) {
              try {
                  driver.get(url);
                  System.out.println("Opened URL: " + url);
                  wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

                  Thread.sleep(5000);

                  // Navigate back to the list of Latest AIR online judgement
                  driver.navigate().back();

                  // Wait until the list is reloaded
                  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"content-wrapper\"]/div[2]/div[1]")));
                  System.out.println("Returned to Latest citation Judgements list");
              } catch (Exception e) {
                  System.err.println("Error navigating to URL: " + url);
                  e.printStackTrace();
              }
          }
          driver.quit();
          System.out.println("Task completed successfully");
      }
  

    }

        
   