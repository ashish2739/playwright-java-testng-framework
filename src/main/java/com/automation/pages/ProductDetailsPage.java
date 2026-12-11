package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ProductDetailsPage extends BasePage {

    private final Locator name;
    private final Locator description;
    private final Locator price;
    private final Locator addButton;
    private final Locator removeButton;
    private final Locator backButton;

    public ProductDetailsPage(Page page) {
        super(page);
        this.name = page.locator("[data-test='inventory-item-name']");
        this.description = page.locator("[data-test='inventory-item-desc']");
        this.price = page.locator("[data-test='inventory-item-price']");
        this.addButton = page.locator("[data-test='add-to-cart']");
        this.removeButton = page.locator("[data-test='remove']");
        this.backButton = page.locator("[data-test='back-to-products']");
    }

    public String getName() { return name.textContent(); }
    public String getDescription() { return description.textContent(); }
    public String getPriceText() { return price.textContent(); }

    public ProductDetailsPage addToCart() {
        addButton.click();
        return this;
    }

    public boolean isRemoveVisible() {
        return removeButton.isVisible();
    }

    public void backToProducts() {
        backButton.click();
    }
}
