package com.test.boss;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.test.AirInfotech.For_Single_UserLogin;

public class Journals {

    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            For_Single_UserLogin login = new For_Single_UserLogin();
            driver = login.login();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Updated to use Duration

            System.out.println("Title: " + driver.getTitle());

            // Locate and click the menu
            WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"menu\"]")));
            menu.click();

            // Locate the scrollable menu element and scroll
            WebElement sideMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='side-menu']")));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", sideMenu);
            System.out.println("Scrolled the side menu bar successfully");

            // Click on equal citation in the side menu
            WebElement citationLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"side-menu\"]/ul/li[4]/ul/li[5]/a/div")));
            citationLink.click();
            System.out.println("Clicked on equal citation field");

            // Open the equal citation (journals)
            WebElement journalInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"content-wrapper\"]/div/div[1]/div[1]/div[1]/div/div/div[1]/input")));
            journalInput.click();
            System.out.println("Opened journals list");

            // Locate the elements containing journal names
            List<WebElement> journalElements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@id=\"content-wrapper\"]/div/div[1]/div[1]/div[1]/div/div/div[2]")));

            for (WebElement journal : journalElements) {
                // Click on the journal to expand or view details
                journal.click();
                System.out.println("Clicked on journal");

                // Wait for the content to load
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"content-wrapper\"]/div/div[1]/div[1]/div[3]")));

                // Find the years related to the journal
                List<WebElement> yearElements = driver.findElements(By.xpath("//*[@id=\"content-wrapper\"]/div/div[1]/div[1]/div[3]")); // Adjust if necessary

                // Print out the years to the console
                for (WebElement year : yearElements) {
                    System.out.println(year.getText());
                }
                
                // Optionally navigate back to the journal list
                // For example: driver.findElement(By.cssSelector(".back-button")).click();
            }

        } catch (Exception e) {
            e.printStackTrace();
        } 
//        finally {
//            if (driver != null) {
//                driver.quit();
//            }
//        }
    }
}
