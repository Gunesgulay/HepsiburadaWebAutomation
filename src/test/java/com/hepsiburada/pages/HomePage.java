package com.hepsiburada.pages;

import com.hepsiburada.base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;
import static com.hepsiburada.element.HomePageElements.*;

public class HomePage extends BaseTest {

    public void clickAcceptCookiesButton() {

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement acceptCookiesButton = wait.until(ExpectedConditions.elementToBeClickable(ACCEPT_COOKIES));
            acceptCookiesButton.click();
        } catch (Exception e) {
            System.out.println("Accept cookies button could not be found or clicked: " + e.getMessage());
        }
    }

    public void searchProduct(String productName) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        int attempts = 0;
        while (attempts < 3) {
            try {
                WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_BOX));
                searchBox.click();
                searchBox.sendKeys(productName + Keys.ENTER);
                break;
            } catch (StaleElementReferenceException e) {
                System.out.println("StaleElementReferenceException caught, retrying... Attempt: " + (attempts + 1));
            } catch (ElementClickInterceptedException e) {
                System.out.println("ElementClickInterceptedException caught, trying JS click... Attempt: " + (attempts + 1));
                try {
                    WebElement searchBox = driver.findElement(SEARCH_BOX);
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript("arguments[0].click();", searchBox);
                    Thread.sleep(500); 
                    searchBox.sendKeys(productName + Keys.ENTER);
                    break;
                } catch (Exception jsException) {
                    System.out.println("JS click failed: " + jsException.getMessage());
                }
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
            attempts++;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }
        }
        
        if (attempts == 3) {
            Assert.fail("Could not search for product after 3 attempts.");
        }
    }
}
