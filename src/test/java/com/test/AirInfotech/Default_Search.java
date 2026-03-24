package com.test.AirInfotech;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.Scanner; // Import Scanner class to take user input

import io.github.bonigarcia.wdm.WebDriverManager;

public class Default_Search {
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		RemoteWebDriver driver = new ChromeDriver();

		Thread.sleep(1000);
		driver.get("https://airinfotech.in/login");
		Thread.sleep(1000);
		driver.findElement(By.name("email")).sendKeys("aasawarideshmukh34@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.name("password")).sendKeys("aasawarid");
		System.out.println("Entered username and password successfully");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"btnSearch\"]")).click();
		System.out.println("User is logged in successfully");

		Thread.sleep(1000);
		Scanner scanner = new Scanner(System.in);

		// Loop for multiple search queries
		while (true) {
			System.out.print("Enter the search term (or type 'exit' to quit): ");
			String searchTerm = scanner.nextLine();

			if (searchTerm.equalsIgnoreCase("exit")) {
				System.out.println("Exiting the program...");
				break;
			}

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("input")));
			searchField.clear();
			searchField.sendKeys(searchTerm);         // use to give input in default search field
			System.out.println("Searching for: " + searchTerm);

			WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("/html/body/div[1]/div[1]/div/div[1]/div/form/div/div/div[2]/button")));
			searchButton.click();
			System.out.println("Click the search button");

			// Wait for the page to load after the search
			wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("/html/body/div[1]/div[1]/div/div[1]/div/form/div/div/div[2]"))); 
			Thread.sleep(5000);

			// Click on any desired element after search
			WebElement searchResult = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("/html/body/div[1]/div[1]/div/div/div[2]/div/div[2]/div[2]/div/div/div[1]")));
			searchResult.click();
			System.out.println("Opened result");
			
			// Small delay to simulate user interaction
            Thread.sleep(3000);

         // Navigate back twice to return to the main search page
            driver.navigate().back();  // First back
            System.out.println("Navigated back once");
            Thread.sleep(2000); // Wait for the page to load properly

            driver.navigate().back();  // Second back
            System.out.println("Navigated back twice");

            // Wait until search field is visible again before the next search
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("input")));
        
			Thread.sleep(1000);
//            WebElement openFirstResult = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[1]/div[1]/div/div/div[2]/div/div[2]/div[2]/div/div/div[1]")));
//            openFirstResult.click();
		}
		// scanner.close();
		// driver.quit();
	}
}
