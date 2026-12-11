package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

public class CartPage extends BasePage {

    private final Locator title;
    private final Locator items;
    private final Locator itemNames;
    private final Locator itemPrices;
    private final Locator checkoutButton;
    private final Locator continueShoppingButton;

    public CartPage(Page page) {
        super(page);
        this.title = page.locator("[data-test='title']");
        this.items = page.locator("[data-test='inventory-item']");
        this.itemNames = page.locator("[data-test='inventory-item-name']");
        this.itemPrices = page.locator("[data-test='inventory-item-price']");
        this.checkoutButton = page.locator("[data-test='checkout']");
        this.continueShoppingButton = page.locator("[data-test='continue-shopping']");
    }

    public boolean isLoaded() {
        return title.isVisible() && "Your Cart".equals(title.textContent());
    }

    public int getItemCount() {
        return items.count();
    }

    public List<String> getItemNames() {
        return itemNames.allInnerTexts();
    }

    public List<String> getItemPriceTexts() {
        return itemPrices.allInnerTexts();
    }

    public CartPage removeItem(String productName) {
        page.locator("[data-test='remove-" + slug(productName) + "']").click();
        return this;
    }

    public void checkout() {
        checkoutButton.click();
    }

    public void continueShopping() {
        continueShoppingButton.click();
    }
}
