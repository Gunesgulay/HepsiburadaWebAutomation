package com.hepsiburada.pages;

import com.hepsiburada.base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.Random;
import java.util.Set;
import static com.hepsiburada.element.ProductListPageElements.*;

public class ProductListPage extends BaseTest {

    public void selectRandomProduct() {
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(PRODUCT_LIST));
        
        List<WebElement> products = driver.findElements(PRODUCT_LIST);
        Random random = new Random();
        int randomIndex = random.nextInt(products.size());
        
        WebElement selectedProduct = products.get(randomIndex);
        
        System.out.println("Selected product index: " + randomIndex);

        String originalWindow = driver.getWindowHandle();
        
        wait.until(ExpectedConditions.elementToBeClickable(selectedProduct)).click();
        
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        
        Set<String> allWindows = driver.getWindowHandles();
        
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                System.out.println("Driver successfully switched to the new tab.");
                break;
            }
        }
    }
}
