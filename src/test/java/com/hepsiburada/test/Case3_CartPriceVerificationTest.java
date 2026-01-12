package com.hepsiburada.test;

import com.hepsiburada.pages.CartPage;
import com.hepsiburada.pages.HomePage;
import com.hepsiburada.pages.ProductListPage;
import com.hepsiburada.pages.ProductDetailPage;
import com.hepsiburada.config.ConfigFileReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Case3_CartPriceVerificationTest extends com.hepsiburada.base.BaseTest {

    HomePage homePage = new HomePage();
    ProductListPage productListPage = new ProductListPage();
    ProductDetailPage productDetailPage = new ProductDetailPage();
    CartPage cartPage = new CartPage();
    ConfigFileReader configFileReader = new ConfigFileReader();

    @Test(description = "Cart Price Verification Test")
    public void cartPriceVerificationTest() throws InterruptedException {

        String productName = configFileReader.getProductName();

        homePage.clickAcceptCookiesButton();
        homePage.searchProduct(productName);
        productListPage.selectRandomProduct();
        productDetailPage.verifyPageLoaded();
        double productPagePrice = productDetailPage.getMainProductPrice();
        productDetailPage.addToCart();
        productDetailPage.clickGoToCartOnPopup();
        double cartPrice = cartPage.getCartPrice();
        Assert.assertEquals(cartPrice, productPagePrice, "❌ ERROR: The price in the cart is not the same as the price on the product page!");
        System.out.println("✅ TEST PASSED: Prices are exactly equal.");
    }
}