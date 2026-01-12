package com.hepsiburada.pages;

import com.hepsiburada.base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;
import java.util.List;
import static com.hepsiburada.element.ProductDetailPageElements.*;

public class ProductDetailPage extends BaseTest {

    public void verifyPageLoaded() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(PRODUCT_TITLE));
        System.out.println("Page fully loaded.");
    }

    public void sortReviewsByNewest() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            WebElement reviewsTab = wait.until(ExpectedConditions.elementToBeClickable(REVIEWS_TAB));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", reviewsTab);
            reviewsTab.click();
            System.out.println("Clicked on Reviews tab.");
            
            WebElement sortDropdown = wait.until(ExpectedConditions.elementToBeClickable(SORT_DROPDOWN));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", sortDropdown);
            sortDropdown.click();
            
            WebElement newestOption = wait.until(ExpectedConditions.presenceOfElementLocated(SORT_OPTION_NEWEST));
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", newestOption);
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", newestOption);

            System.out.println("✅ Reviews sorted by 'Newest'.");

        } catch (Exception e) {
            Assert.fail("Error sorting reviews! Error: " + e.getMessage());
        }
    }

    public void clickThumbsUpAndVerify() {
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        List<WebElement> thumbsUpList = driver.findElements(THUMBS_UP_BUTTONS);

        if (thumbsUpList.isEmpty()) {
            System.out.println("No reviews found for this product or 'Like' button not found. Skipping operation.");
            return; 
        }

        try {
            System.out.println("Review found, clicking on the first one...");
            WebElement firstButton = thumbsUpList.get(0); 
            
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", firstButton);
            Thread.sleep(500); 
            js.executeScript("arguments[0].click();", firstButton);
            
            WebElement thanksText = wait.until(ExpectedConditions.visibilityOfElementLocated(THANKS_MESSAGE));
            
            System.out.println("✅ 'Thank You' text seen: " + thanksText.getText());

        } catch (Exception e) {
            Assert.fail("Error during like operation: " + e.getMessage());
        }
    }

    public boolean isOtherSellersVisible() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        List<WebElement> otherSellersSection = driver.findElements(OTHER_SELLERS_SECTION);

        if (otherSellersSection.isEmpty()) {
            System.out.println("'Other Sellers' section NOT found. Only main seller exists.");
            return false;
        }

        WebElement section = otherSellersSection.get(0);
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", section);

        System.out.println("✅ 'Other Sellers' section is VISIBLE (verified with data-test-id).");
        return true;
    }

    private double parsePrice(String priceText) {

        String cleanPrice = priceText.replaceAll("[^0-9,]", "");
        cleanPrice = cleanPrice.replace(",", ".");
        return Double.parseDouble(cleanPrice);
    }

    public void addCheapestProductToCart() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        boolean hasOtherSellers = isOtherSellersVisible();

        WebElement mainPriceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(MAIN_PRODUCT_PRICE));
        double minPrice = parsePrice(mainPriceElement.getText());
        WebElement targetButton = driver.findElement(MAIN_ADD_TO_CART_BTN);

        System.out.println("Main Seller Price: " + minPrice);

        if (hasOtherSellers) {
            List<WebElement> otherSellers = driver.findElements(OTHER_SELLERS_ROWS);
            System.out.println("Number of other sellers found: " + otherSellers.size());

            for (WebElement sellerRow : otherSellers) {
                try {
                    WebElement priceElement = sellerRow.findElement(OTHER_SELLER_PRICE);
                    double sellerPrice = parsePrice(priceElement.getText());

                    System.out.println("Other Seller Price: " + sellerPrice);

                    if (sellerPrice < minPrice) {
                        minPrice = sellerPrice;
                        targetButton = sellerRow.findElement(OTHER_SELLER_GO_TO_PRODUCT_BTN);
                        System.out.println("A cheaper seller found!");
                    }
                } catch (Exception e) {
                    System.out.println("Error reading seller row, skipping...");
                }
            }
        } else {
            System.out.println("No other sellers, continuing with main product.");
        }

        System.out.println("Decided lowest price: " + minPrice + ". Adding to cart...");

        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", targetButton);
        wait.until(ExpectedConditions.elementToBeClickable(targetButton));
        js.executeScript("arguments[0].click();", targetButton);

        System.out.println("✅ Product added to cart.");
    }

    public double getMainProductPrice() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(MAIN_PRODUCT_PRICE));

        double price = parsePrice(priceElement.getText());

        System.out.println("Product Detail Page Price Saved: " + price);
        return price;
    }

    public void addToCart() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(MAIN_ADD_TO_CART_BTN));

        js.executeScript("arguments[0].click();", addBtn);
        System.out.println("'Add to Cart' button clicked.");

        try { Thread.sleep(2000); } catch (InterruptedException e) {}
    }

    public void clickGoToCartOnPopup() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            WebElement goToCartBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(POPUP_GO_TO_CART_BTN));

            goToCartBtn.click();
            System.out.println("'Go to Cart' button on popup clicked.");

        } catch (Exception e) {
            System.out.println("Popup did not open or button not found. Maybe manual navigation is needed?");
        }
    }
}
