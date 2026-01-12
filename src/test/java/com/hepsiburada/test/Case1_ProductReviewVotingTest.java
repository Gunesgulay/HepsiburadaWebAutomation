package com.hepsiburada.test;

import com.hepsiburada.pages.HomePage;
import com.hepsiburada.pages.ProductListPage;
import com.hepsiburada.pages.ProductDetailPage;
import com.hepsiburada.config.ConfigFileReader;
import org.testng.annotations.Test;

public class Case1_ProductReviewVotingTest extends com.hepsiburada.base.BaseTest {

    HomePage homePage = new HomePage();
    ProductListPage productListPage = new ProductListPage();
    ProductDetailPage productDetailPage = new ProductDetailPage();
    ConfigFileReader configFileReader = new ConfigFileReader();

    @Test(description = "Product Review Voting Test")
    public void productReviewVotingTest() throws InterruptedException {

        String productName = configFileReader.getProductName();

        homePage.clickAcceptCookiesButton();
        homePage.searchProduct(productName);
        productListPage.selectRandomProduct();
        productDetailPage.verifyPageLoaded();
        productDetailPage.sortReviewsByNewest();
        productDetailPage.clickThumbsUpAndVerify();
    }
}
