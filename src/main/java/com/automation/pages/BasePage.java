package com.automation.pages;

import com.microsoft.playwright.Page;

public abstract class BasePage {

    protected final Page page;
    public final HeaderComponent header;   // shared menu/cart; not shown on the login screen

    protected BasePage(Page page) {
        this.page = page;
        this.header = new HeaderComponent(page);
    }

    public String getTitle() {
        return page.title();
    }

    public String getCurrentUrl() {
        return page.url();
    }

    /** "Sauce Labs Backpack" -> "sauce-labs-backpack" (used in data-test attributes). */
    protected static String slug(String productName) {
        return productName.toLowerCase().replace(" ", "-");
    }
}
