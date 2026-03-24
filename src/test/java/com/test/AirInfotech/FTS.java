package com.test.AirInfotech;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FTS {
	private static final CharSequence folderInput = null;

	public static void main(String[] args) throws InterruptedException, Exception {
		
		 For_Single_UserLogin login = new For_Single_UserLogin();
         WebDriver driver1 = login.login();
         System.out.println("Title: " + driver1.getTitle());
         WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(10));
         
       //take xpath of menu bar
        driver1.findElement(By.xpath("//*[@id=\"menu\"]")).click(); 
        Thread.sleep(1000);

      //take xpath up to scroll bar
        WebElement sideMenu = driver1.findElement(By.xpath("//*[@id='side-menu']"));  

        // Scroll the side menu bar
        JavascriptExecutor js = (JavascriptExecutor) driver1;
        js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", sideMenu);
        System.out.println("Scrolled the side menu bar successfully");
       
        Thread.sleep(2000);
        WebElement ftsInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/div[1]/div[1]/ng-include/div/div[1]/ul/li[4]/ul/li[1]/a/div")));
        ftsInput.click();
        
        WebElement selectAll = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/div[1]/div/div/div/div[1]/div[3]/button[1]")));
        selectAll.click();
 //       WebElement enterTextInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/div[1]/div/div/div/form/div[1]/div/div/div/input")));
 //       enterTextInput.click();
        
      
        		Thread.sleep(1000);
        Scanner scanner = new Scanner(System.in);
        boolean fts=true;
        while (fts) {                                      //for continue the user inputs
            System.out.print("Enter the any keyword (or type 'exit' to quit): ");
            String searchTerm = scanner.nextLine(); 
            
            if (searchTerm.equalsIgnoreCase("exit")) {
                System.out.println("Exiting the program...");
                break;
            }

            WebDriverWait wait1 = new WebDriverWait(driver1, Duration.ofSeconds(20));
            WebElement searchField = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//body/div[1]/div[1]/div[1]/div[1]/form[1]/div[1]/div[1]/div[1]/div[1]/input[1]")));
            searchField.clear(); 
            searchField.sendKeys(searchTerm); // use to give input in defaultsearch field
            System.out.println("Searching for: " + searchTerm);
            Thread.sleep(1000);
            
            WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body/div[1]/div[1]/div[1]/div[1]/form[1]/div[2]/div[2]/div[2]/button[1]")));
            searchInput.click();
            Thread.sleep(1000);
            
            WebElement bookmarkList = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[1]/div[4]/div[1]/ul[1]/li[1]/a[1]/button[1]")));
            bookmarkList.click();
            Thread.sleep(500);
            
            // Identify and select the first checkbox in the bookmark list
            WebElement checkbox1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/ul[1]/li[1]/input[1]")));
            if (!checkbox1.isSelected()) {
                checkbox1.click(); // Check the first checkbox
                System.out.println("Checked the first checkbox");
            }
            Thread.sleep(1000);

            // Identify and select the second checkbox in the bookmark list
            WebElement checkbox2 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/ul[1]/li[2]/input[1]")));
            if (!checkbox2.isSelected()) {
                checkbox2.click(); // Check the second checkbox
                System.out.println("Checked the second checkbox");
            }
            Thread.sleep(1000);
            // Add the selected bookmarks to a folder (Example action - update as per your application's behavior)
            WebElement addToFolderButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/button[1]"))); // Change the XPath as per actual button
            addToFolderButton.click();
            System.out.println("Added selected bookmarks to folder.");
            Thread.sleep(1000);

            WebElement selectFolder = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[2]/ul[1]/li[2]/button[1]"))); // Change the XPath as per actual button
            selectFolder.click();
            System.out.println("Clicked on add bookmarks button.");
            Thread.sleep(1000);
  
//            // Click on Citation Bookmark Button
//            WebElement citationBookmarkButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[2]/div[1]/div[1]/div[4]"))); // Update this XPath as per the actual Citation Bookmark button
//            citationBookmarkButton.click();
//            System.out.println("Clicked on Citation's Bookmark button.");
//            Thread.sleep(1000);
//            
//            WebElement digestView = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[1]/div[4]/div[1]/ul[1]/li[2]/a[1]")));           		
//            digestView.click();
//            System.out.println("open digest view");
       
//        WebElement selectAll = wait1.until(ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/div[1]/div/div/div/div[1]/div[3]/button[1]")));
//        selectAll.click();
//        Thread.sleep(2000);
//        WebElement courtName = wait1.until(ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/div[1]/div/div/div/div[2]/div[1]/multiselect/div/div[1]/div/input[2]")));
//        courtName.click();
//        Thread.sleep(2000);
//        WebElement yearName = wait1.until(ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/div[1]/div/div/div/div[2]/div[5]/div/multiselect/div/div[1]/div/input[2]")));
//        yearName.click();
//        Thread.sleep(2000);
//        WebElement enterSearch = wait1.until(ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/div[1]/div/div/div/form/div[1]/div/div/div/input")));
//        enterSearch.click();
//        Thread.sleep(2000);
//        WebElement searchButton = wait1.until(ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/div[1]/div/div/div/form/div[2]/div[2]/div[2]/button")));
//        searchButton.click();
//        Thread.sleep(2000);
}
}
}