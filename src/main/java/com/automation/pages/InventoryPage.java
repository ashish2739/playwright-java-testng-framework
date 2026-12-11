package com.automation.pages;

import com.automation.utils.PriceUtil;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

public class InventoryPage extends BasePage {

    private final Locator pageTitle;
    private final Locator items;
    private final Locator itemNames;
    private final Locator itemPrices;
    private final Locator sortDropdown;

    public InventoryPage(Page page) {
        super(page);
        this.pageTitle = page.locator("[data-test='title']");
        this.items = page.locator("[data-test='inventory-item']");
        this.itemNames = page.locator("[data-test='inventory-item-name']");
        this.itemPrices = page.locator("[data-test='inventory-item-price']");
        this.sortDropdown = page.locator("[data-test='product-sort-container']");
    }

    public boolean isLoaded() {
        return pageTitle.isVisible() && "Products".equals(pageTitle.textContent());
    }

    public int getProductCount() {
        return items.count();
    }

    public List<String> getProductNames() {
        return itemNames.allInnerTexts();
    }

    public List<Double> getProductPrices() {
        return itemPrices.allInnerTexts().stream().map(PriceUtil::parse).toList();
    }

    /** value: az | za | lohi | hilo */
    public InventoryPage sortBy(String value) {
        sortDropdown.selectOption(value);
        return this;
    }

    public InventoryPage addToCart(String productName) {
        page.locator("[data-test='add-to-cart-" + slug(productName) + "']").click();
        return this;
    }

    public InventoryPage removeFromCart(String productName) {
        page.locator("[data-test='remove-" + slug(productName) + "']").click();
        return this;
    }

    public boolean isRemoveButtonVisible(String productName) {
        return page.locator("[data-test='remove-" + slug(productName) + "']").isVisible();
    }

    public boolean isAddButtonVisible(String productName) {
        return page.locator("[data-test='add-to-cart-" + slug(productName) + "']").isVisible();
    }

    public void openProduct(String productName) {
        itemNames.filter(new Locator.FilterOptions().setHasText(productName)).first().click();
    }

    public String getFirstProductName() {
        return itemNames.first().textContent();
    }

    public String getFirstProductPriceText() {
        return itemPrices.first().textContent();
    }
}
