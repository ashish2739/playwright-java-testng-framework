package com.automation.pages;

import com.automation.utils.PriceUtil;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

public class CheckoutOverviewPage extends BasePage {

    private final Locator title;
    private final Locator itemNames;
    private final Locator itemPrices;
    private final Locator subtotal;
    private final Locator tax;
    private final Locator total;
    private final Locator finishButton;

    public CheckoutOverviewPage(Page page) {
        super(page);
        this.title = page.locator("[data-test='title']");
        this.itemNames = page.locator("[data-test='inventory-item-name']");
        this.itemPrices = page.locator("[data-test='inventory-item-price']");
        this.subtotal = page.locator("[data-test='subtotal-label']");
        this.tax = page.locator("[data-test='tax-label']");
        this.total = page.locator("[data-test='total-label']");
        this.finishButton = page.locator("[data-test='finish']");
    }

    public boolean isLoaded() {
        return title.isVisible() && title.textContent().contains("Checkout: Overview");
    }

    public List<String> getItemNames() {
        return itemNames.allInnerTexts();
    }

    public double getSumOfItemPrices() {
        return itemPrices.allInnerTexts().stream().mapToDouble(PriceUtil::parse).sum();
    }

    public double getSubtotal() { return PriceUtil.parse(subtotal.textContent()); }
    public double getTax() { return PriceUtil.parse(tax.textContent()); }
    public double getTotal() { return PriceUtil.parse(total.textContent()); }

    public void finish() {
        finishButton.click();
    }
}
