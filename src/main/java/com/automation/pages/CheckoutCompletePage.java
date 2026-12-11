package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutCompletePage extends BasePage {

    private final Locator header;
    private final Locator backHomeButton;

    public CheckoutCompletePage(Page page) {
        super(page);
        this.header = page.locator("[data-test='complete-header']");
        this.backHomeButton = page.locator("[data-test='back-to-products']");
    }

    public String getHeaderText() {
        return header.textContent();
    }

    public void backHome() {
        backHomeButton.click();
    }
}
