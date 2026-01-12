package com.hepsiburada.element;

import org.openqa.selenium.By;

public class ProductDetailPageElements {

    public static final By PRODUCT_TITLE = By.cssSelector("h1[data-test-id='title']");
    public static final By REVIEWS_TAB = By.xpath("//button[@aria-controls='Reviews']");
    public static final By SORT_DROPDOWN = By.xpath("//div[contains(text(), 'Sırala')]/following-sibling::div");
    public static final By SORT_OPTION_NEWEST = By.xpath("//div[contains(text(), 'En yeni') or contains(text(), 'En Yeni')]");
    public static final By THUMBS_UP_BUTTONS = By.cssSelector("div[class*='thumbsUp']");
    public static final By THANKS_MESSAGE = By.xpath("//span[contains(text(), 'Teşekkür Ederiz')]");
    public static final By OTHER_SELLERS_SECTION = By.cssSelector("div[data-test-id='other-merchants']");
    public static final By MAIN_PRODUCT_PRICE = By.cssSelector("div[data-test-id='default-price']");
    public static final By MAIN_ADD_TO_CART_BTN = By.cssSelector("button[data-test-id='addToCart']");
    public static final By OTHER_SELLERS_ROWS = By.xpath("//div[@data-test-id='other-merchants']//div[.//button[contains(text(), 'Ürüne git')]]/parent::div");
    public static final By OTHER_SELLER_PRICE = By.cssSelector("[data-test-id='price-current-price']");
    public static final By OTHER_SELLER_GO_TO_PRODUCT_BTN = By.xpath(".//button[contains(text(), 'Ürüne git')]");
    public static final By POPUP_GO_TO_CART_BTN = By.xpath("//button[contains(text(), 'Sepete git')]");
}
