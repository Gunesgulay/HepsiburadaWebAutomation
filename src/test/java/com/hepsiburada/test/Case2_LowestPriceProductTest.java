package com.hepsiburada.test;

import com.hepsiburada.pages.HomePage;
import com.hepsiburada.pages.ProductListPage;
import com.hepsiburada.pages.ProductDetailPage;
import com.hepsiburada.config.ConfigFileReader;
import org.testng.annotations.Test;

public class Case2_LowestPriceProductTest extends com.hepsiburada.base.BaseTest {

    HomePage homePage = new HomePage();
    ProductListPage productListPage = new ProductListPage();
    ProductDetailPage productDetailPage = new ProductDetailPage();
    ConfigFileReader configFileReader = new ConfigFileReader();

    @Test(description = "Lowest Price Product Test")
    public void lowestPriceProductTest() throws InterruptedException {

        String productName = configFileReader.getProductName();

        homePage.clickAcceptCookiesButton();
        homePage.searchProduct(productName);
        productListPage.selectRandomProduct();
        productDetailPage.isOtherSellersVisible();
        productDetailPage.addCheapestProductToCart();
    }
}