package com.test.AirInfotech;


	import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

	public class Side_Menu_Bar {
			private static Object sideMenu;

			public static void main(String[] args) throws Exception {
			WebDriverManager.chromedriver().setup();	
		    WebDriver driver=new ChromeDriver(); 
			Thread.sleep(1000);
			
			
			driver.get("https://infotechtest.airvisioninfinity.com/login");
			Thread.sleep(1000);
			driver.findElement(By.name("email")).sendKeys("aasawarideshmukh34@gmail.com");

			Thread.sleep(1000);
			driver.findElement(By.name("password")).sendKeys("aasawarid");
			
			System.out.println( "Enter username and password successfully" );
			Thread.sleep(1000);

			driver.findElement(By.xpath("//*[@id=\"btnSearch\"]")).click();
			System.out.println("Successfully user is Logined");
			
			  try {

		          // Initialize WebDriverWait
		            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		            // Wait for the trigger element to be clickable and click it
		            WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("menu")));
		            menuButton.click();
		            
		         // Locate the scrollable menu element
		            WebElement sideMenu = driver.findElement(By.xpath("//*[@id='side-menu']"));  //take xpath up to scroll bar


		           // Now the side menu should be open. You can interact with the side menu elements here.
		            // Example: Locate an element inside the side menu
		          // WebElement sidebar = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sidebar-wrapper")));
		            System.out.println("Successfully open the side menu bar");
		            
		            // Scroll the side menu bar
		            JavascriptExecutor js = (JavascriptExecutor) driver;
		            js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", sideMenu);

		            System.out.println("Scrolled the side menu bar successfully");

		            // Perform further actions if needed
		            // ...

		        } catch (Exception e) {
		            e.printStackTrace();
		        } finally {
		            // Close the browser
		            //driver.quit();
		        }
		    }
		
    
        }
    					



