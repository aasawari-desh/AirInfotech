package com.test.boss;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.test.AirInfotech.For_Single_UserLogin;

import java.time.Duration;
import java.util.List;


public class dasbordfun {
//private static List<WebElement> yearOptions;

//	private static List<WebElement> yearOptions;

	public static void main(String[] args) throws InterruptedException, Exception {
	
        For_Single_UserLogin login = new For_Single_UserLogin();
        
        WebDriver driver1 = login.login();
        System.out.println("Title " + driver1.getTitle());
        
        // Locate and click the menu
        driver1.findElement(By.xpath("//*[@id=\"menu\"]")).click(); 
        Thread.sleep(1000);

        // Locate the scrollable menu element
        WebElement sideMenu = driver1.findElement(By.xpath("//*[@id='side-menu']"));
        
        // Scroll the side menu bar
        JavascriptExecutor js = (JavascriptExecutor) driver1;
        js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", sideMenu);

        System.out.println("Scrolled the side menu bar successfully");
        Thread.sleep(2000);
        
        // Click on equal citation in the side menu
        driver1.findElement(By.xpath("//*[@id=\"side-menu\"]/ul/li[4]/ul/li[5]/a/div")).click();
        System.out.println("Clicked on equal citation field");
        Thread.sleep(2000);
        
        // Open the equal citation (journals)
        WebElement journalInput = driver1.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[1]/div[1]/div[1]/div/div/div[1]/input"));
        journalInput.click();
        System.out.println("Opened journals list");
        Thread.sleep(2000);

        // Locate the dropdown menu and get all journal options
        WebElement dropdownMenu = driver1.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[1]/div[1]/div[1]/div/div/div[2]"));
        List<WebElement> journalOptions = dropdownMenu.findElements(By.tagName("div"));
        System.out.println("Opened dropdown of all journals");

     // Iterate through each journal option
        for (int i = 0; i < journalOptions.size(); i++) {
            // Refresh the list of journals in each loop iteration to avoid stale elements
            journalOptions = dropdownMenu.findElements(By.tagName("div"));
            WebElement journal = journalOptions.get(i);
            String journalText = journal.getText();
            journal.click();
            System.out.println("click on journal");
            System.out.println("Selecting Journal: " + journalText);

            // Scroll the journal element into view and click it
            js.executeScript("arguments[0].scrollIntoView(true);", journal);
            try {
                waitForElementToBeClickable(driver1, journal).click();
            } catch (Exception e) {
                System.out.println("Failed to click journal element, attempting JavaScript click.");
                js.executeScript("arguments[0].click();", journal);
            }
            Thread.sleep(2000);

            // Now fetch the year options for the selected journal
            WebElement yearDropdownMenu = driver1.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[1]/div[1]/div[2]/div/div/div[2]"));
            List<WebElement> yearOptions = yearDropdownMenu.findElements(By.tagName("div"));

            // Check if yearOptions is populated
            if (yearOptions != null && !yearOptions.isEmpty()) {
                System.out.println("Years available for " + journalText + ":");
                for (int j = 0; j < yearOptions.size(); j++) {
                    WebElement year = yearOptions.get(j);
                    String yearText = year.getText();
                    System.out.println("  Year: " + yearText);

                    // Scroll the year element into view and click it
                    js.executeScript("arguments[0].scrollIntoView(true);", year);

                    try {
                        waitForElementToBeClickable(driver1, year).click();
                    } catch (Exception e) {
                        System.out.println("Failed to click year element, attempting JavaScript click.");
                        js.executeScript("arguments[0].click();", year);
                    }

                    Thread.sleep(1000);  // Wait before interacting with the next element
                }
            } else {
                System.out.println("No year options available for " + journalText + ".");
            }
            

            // Reopen the journal dropdown for the next iteration
            waitForElementToBeClickable(driver1, journalInput).click();
            Thread.sleep(1000);
           
        }
    }

    // Method to wait for an element to be clickable
    private static WebElement waitForElementToBeClickable(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
}