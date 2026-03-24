package com.test.AirInfotech;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

public class V2 {
	 public static void main(String[] args) {
		 try {
	            // Login instance
	            For_Single_UserLogin login = new For_Single_UserLogin();
	            WebDriver driver1 = login.login();
	            System.out.println("Title: " + driver1.getTitle());
	            WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(10));
	            JavascriptExecutor js = (JavascriptExecutor) driver1;

	            // Open side menu
	            WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='menu']")));
	            menuButton.click();
	            System.out.println("Opened side menubar");

	            // Click on citation search
	            WebElement citationSearch = wait.until(ExpectedConditions.elementToBeClickable(
	                    By.xpath("/html/body/div[1]/div[1]/ng-include/div/div[1]/ul/li[2]/ul/li[1]")));
	            citationSearch.click();
	            System.out.println("Clicked on citation search module");

	            Scanner scanner = new Scanner(System.in);
	            boolean continueInput = true;

	            while (continueInput) {
	                // Re-locate the journals input field for each iteration
	                WebElement journalsInput = wait.until(ExpectedConditions.presenceOfElementLocated(
	                        By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[1]/div/div/div[1]/input")));
	                js.executeScript("arguments[0].scrollIntoView(true);", journalsInput);
	                js.executeScript("arguments[0].value = '';", journalsInput);  // Clear input with JavaScript
	                journalsInput.click();

	                // Wait for the suggestions dropdown to appear
	                List<WebElement> journalSuggestions = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
	                        By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[1]/div/div/div[2]")));

	                System.out.println("Available Journal Suggestions:");
	                for (WebElement suggestion : journalSuggestions) {
	                    System.out.println(suggestion.getText());
	                }

	                // Enter journal name
	                System.out.print("Enter expected journal: ");
	                String journal = scanner.nextLine();
	                journalsInput.sendKeys(journal);

	                // Select the matching suggestion
	                for (WebElement suggestion : journalSuggestions) {
	                    if (suggestion.getText().contains(journal)) {
	                        suggestion.click();
	                        break;
	                    }
	                }

	                Thread.sleep(2000);
	                // Display available court options
	                List<WebElement> courtSuggestions = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
	                        By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[2]/div/div/div[2]/div/div/div")));

	                System.out.println("Available Court Suggestions:");
	                for (WebElement suggestion : courtSuggestions) {
	                    System.out.println(suggestion.getText());
	                }

	                // Court input
	                System.out.print("Enter court name: ");
	                String court = scanner.nextLine();
	                WebElement courtInput = wait.until(ExpectedConditions.presenceOfElementLocated(
	                        By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[2]/div/div/div[1]/input")));
	                js.executeScript("arguments[0].value = '';", courtInput);
	                courtInput.click();
	                courtInput.sendKeys(court);

	                // Select the matching court suggestion
	                for (WebElement suggestion : courtSuggestions) {
	                    if (suggestion.getText().contains(court)) {
	                        suggestion.click();
	                        break;
	                    }
	                }

	                Thread.sleep(2000);
	                // Year input
	                System.out.print("Enter year: ");
	                String year = scanner.nextLine();
	                WebElement yearInput = wait.until(ExpectedConditions.presenceOfElementLocated(
	                        By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[3]/div/div/div[1]/input")));
	                js.executeScript("arguments[0].value = '';", yearInput);
	                yearInput.click();
	                yearInput.sendKeys(year);

	                Thread.sleep(2000);
	                WebElement yearOption = wait.until(ExpectedConditions.elementToBeClickable(
	                        By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[3]/div/div/div[2]/div/div/div[2]/div/div")));
	                yearOption.click();

	                Thread.sleep(1000);
	                // Click the search button
	                WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(
	                        By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[2]/div[3]/div[3]/button")));
	                searchButton.click();
	                System.out.println("Search initiated.");

	                Thread.sleep(3000);
	                // Ask for more input
	                System.out.print("Do you want to input data for another user? (yes/no): ");
	                String response = scanner.nextLine();
	                if (!response.equalsIgnoreCase("yes")) {
	                    continueInput = false;
	                    System.out.println("Exiting input loop.");
	                } else {
	                    WebElement resetButton = wait.until(ExpectedConditions.elementToBeClickable(
	                            By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[2]/div[3]/div[1]/button")));
	                    resetButton.click();
	                    System.out.println("Reset the form");
	                }
	            }

	            scanner.close();
	            driver1.quit();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
