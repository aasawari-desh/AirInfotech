package com.test.AirInfotech;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Citation_Search1 {

    public static void main(String[] args) throws Exception {

        For_Single_UserLogin login = new For_Single_UserLogin();
        WebDriver driver1 = login.login();

        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver1;
;

        driver1.get("https://airinfotech.in/indexes/citation");

        // ===== Select Journal =====
        WebElement journalInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[1]/div/div/div[1]/input")
        ));
        journalInput.click();
        System.out.println("Opened journals list");

        // ===== SELECT FIRST JOURNAL =====
        WebElement journalBox = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//input[@type='search'])[1]")
        ));
        journalBox.click();
        System.out.println("Journal dropdown opened");

        List<WebElement> journals = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.xpath("//div[class='ui-select-choices-row ng-scope active']//div[class='ng-binding ng-scope']")
        ));

        WebElement firstJournal = journals.get(0);
        String journalName = firstJournal.getText();

        js.executeScript("arguments[0].click();", firstJournal);
        System.out.println("Selected Journal: " + journalName);
//
//        // ===== Select Court =====
//        WebElement courtInput = wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[2]/div/div/div[1]/input")
//        ));
//        courtInput.click();
//
//        WebElement scCourt = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//div[@class='ui-select-choices-row-inner' and text()='SC']")
//        ));
//        js.executeScript("arguments[0].click();", scCourt);
//        System.out.println("Selected Court: SC");
//        Thread.sleep(1000);
//
//        // ===== Select Year =====
//        WebElement yearInput = wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[1]/div[3]/div/div/div[1]/input")
//        ));
//        yearInput.click();
//
//        WebElement year2023 = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//div[@class='ui-select-choices-row-inner' and text()='2023']")
//        ));
//        js.executeScript("arguments[0].click();", year2023);
//        System.out.println("Selected Year: 2023");
//        Thread.sleep(1000);
//
//        // ===== Click Search =====
//        driver1.findElement(By.xpath("/html/body/div[1]/div/div[1]/div/div[1]/div[2]/div[3]/div[3]/button")).click();
//        System.out.println("Clicked search button");
//
//        // Wait for results to load
//        WebElement resultContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("/html/body/div[1]/div/div[1]/div/div[2]/div/div")
//        ));
//        System.out.println("Results for Journal: AIR SC, Court: SC, Year: 2023");
//        System.out.println("Judgment Result: " + resultContainer.getText());
//
//        driver1.quit();
    }
}