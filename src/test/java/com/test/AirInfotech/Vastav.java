package com.test.AirInfotech;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Vastav {

	public static void main(String[] args) {
        try {
            // Login instance
            For_Single_UserLogin login = new For_Single_UserLogin();
            WebDriver driver1 = login.login();
            System.out.println("Title: " + driver1.getTitle());
            

            driver1.navigate().to("https://airinfotech.in/search/eqcit");
            System.out.println("Clicked on equal citation module");
            WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(10));
            JavascriptExecutor js = (JavascriptExecutor) driver1;

            Scanner scanner = new Scanner(System.in);
            boolean continueInput = true;

            while (continueInput) {
                // Re-locate the journals input field for each iteration
                WebElement journalsInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/input[1]")));
                js.executeScript("arguments[0].scrollIntoView(true);", journalsInput);
                js.executeScript("arguments[0].value = '';", journalsInput);  // Clear input with JavaScript
                journalsInput.click();
                System.out.print("Enter expected journal: ");
                String journal = scanner.nextLine();
                journalsInput.sendKeys(journal);
   //             System.out.println("Entered journal: " + journal);

                // Wait for the suggestions dropdown to appear
                List<WebElement> journalSuggestions = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]")));

                // Select the matching suggestion
                for (WebElement suggestion : journalSuggestions) {
                    if (suggestion.getText().contains(journal)) {
                        suggestion.click();
  //                      System.out.println("Selected journal suggestion: " + suggestion.getText());
                        break;
                    }
                }

                Thread.sleep(2000);
                // Court input
                System.out.print("Enter court name: ");
                String court = scanner.nextLine();
                WebElement courtInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/input[1]")));
                js.executeScript("arguments[0].value = '';", courtInput);
                courtInput.click();
                courtInput.sendKeys(court);

                Thread.sleep(2000);
                // Handle court dropdown if necessary
                WebElement courtOption = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[2]/div/div/div[2]/div/div/div[2]/div/div")));
                courtOption.click();

                Thread.sleep(2000);
                // Year input
                System.out.print("Enter year: ");
                String year = scanner.nextLine();
                WebElement yearInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//input[@id='txtSearch']")));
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
                        By.xpath("//button[@id='btnSearch']")));
                js.executeScript("arguments[0].value = '';", searchButton);  // Clear input with JavaScript
                searchButton.click();
                System.out.println("Search initiated.");

                Thread.sleep(2000);
                // Ask for more input
                System.out.print("Do you want to input data for another user? (yes/no): ");
                String response = scanner.nextLine();
                if (!response.equalsIgnoreCase("yes")) {
                    continueInput = false;
                    System.out.println("Exiting input loop.");
                    
                }
                else {
                	WebElement resetButton = wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[3]/div[1]/button[1]")));
                	resetButton.click();
                    System.out.println("reset the Button");

                }
            }

            scanner.close();
            driver1.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
