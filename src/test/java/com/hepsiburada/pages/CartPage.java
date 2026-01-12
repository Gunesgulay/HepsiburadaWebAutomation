package com.hepsiburada.pages;

import com.hepsiburada.base.BaseTest;
import com.hepsiburada.element.CartPageElements;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage extends BaseTest {
    
    private double parsePrice(String priceText) {

        String cleanPrice = priceText.replaceAll("[^0-9,]", "");
        cleanPrice = cleanPrice.replace(",", ".");
        return Double.parseDouble(cleanPrice);
    }
    
    public double getCartPrice() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(CartPageElements.CART_ITEM_PRICE));
        String priceText = priceElement.getText();
        System.out.println("Price on Cart Page: " + priceText);
        return parsePrice(priceText);
    }
}
