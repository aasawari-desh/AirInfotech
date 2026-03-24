package com.test.AirInfotech;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Equal_citation {

//	private static List<WebElement> yearOptions;

	public static void main(String[] args) throws InterruptedException, Exception {
	
        For_Single_UserLogin login = new For_Single_UserLogin();
        
        WebDriver driver1 = login.login();
        System.out.println("Title " + driver1.getTitle());
        
        // Locate and click the menu
        driver1.findElement(By.xpath("//*[@id=\"menu\"]")).click(); //take xpath of search menu
        
        // Wait for the menu to open
        Thread.sleep(1000);

        // Locate the scrollable menu element
        WebElement sideMenu = driver1.findElement(By.xpath("//*[@id='side-menu']"));  //take xpath up to scroll bar

        // Scroll the side menu bar
        JavascriptExecutor js = (JavascriptExecutor) driver1;
        js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", sideMenu);

        System.out.println("Scrolled the side menu bar successfully");

        Thread.sleep(2000);
        
        // Click on equal citation in the side menu
        driver1.findElement(By.xpath("//*[@id=\"side-menu\"]/ul/li[4]/ul/li[5]/a/div")).click();
        System.out.println("Clicked on equal citation field");
        Thread.sleep(2000);
        
     // Open the equal citation  (journals)
        WebElement journalInput = driver1.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[1]/div[1]/div[1]/div/div/div[1]/input"));
        journalInput.click();
        System.out.println("open journalslist");
        Thread.sleep(2000);

        // Locate the dropdown menu and get all journal options
        WebElement dropdownMenu = driver1.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[1]/div[1]/div[1]/div/div/div[2]"));
        List<WebElement> journalOptions = dropdownMenu.findElements(By.tagName("div"));  // Adjust if necessary
        System.out.println("open dropdown of all journal");

        // Iterate through each journal option
        for (int i = 0; i < journalOptions.size(); i++) {
            
            	 WebElement dropdownMenu1 = driver1.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[1]/div[1]/div[1]/div/div/div[2]"));
                 List<WebElement> journalOptions1 = dropdownMenu1.findElements(By.tagName("div"));  // Adjust if necessary
                WebElement journal = journalOptions1.get(i);
                String journalText = journal.getText();
                System.out.println("Selecting Journal: " + journalText);

             // Scroll the journal element into view and click it
                js.executeScript("arguments[0].scrollIntoView(true);", journal);
                journal.click();
                
                Thread.sleep(2000);
                
             // Now fetch the year options for the selected journal
                WebElement yearDropdownMenu = driver1.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[1]/div[1]/div[1]/div/div/div[2]"));
                List<WebElement> yearOptions = yearDropdownMenu.findElements(By.tagName("div"));


                // Check if yearOptions is populated
               // if (yearOptions != null && !yearOptions.isEmpty()) {
                    // Iterate through each year option for the selected journal
                    for (int j = 0; j < yearOptions.size(); j++) {
                        WebElement year = yearOptions.get(j);
                        String yearText = year.getText();
                        System.out.println("Selecting Year: " + yearText);

                        // Scroll the year element into view and click it
                        js.executeScript("arguments[0].scrollIntoView(true);", year);
                        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(10));
                        wait.until(ExpectedConditions.elementToBeClickable(year)).click();
                        Thread.sleep(1000);

                        // Optional: Add logic here if you need to perform actions after selecting each year
                    }
               // } else {
                //    System.out.println("No year options available for this journal.");
                }
                
                // After selecting years, you may need to re-open the journal dropdown before selecting the next journal
                journalInput.click();
                Thread.sleep(1000);
            }
        }
