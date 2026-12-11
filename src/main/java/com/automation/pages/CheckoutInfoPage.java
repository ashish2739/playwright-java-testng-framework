package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutInfoPage extends BasePage {

    private final Locator title;
    private final Locator firstName;
    private final Locator lastName;
    private final Locator postalCode;
    private final Locator continueButton;
    private final Locator cancelButton;
    private final Locator error;

    public CheckoutInfoPage(Page page) {
        super(page);
        this.title = page.locator("[data-test='title']");
        this.firstName = page.locator("[data-test='firstName']");
        this.lastName = page.locator("[data-test='lastName']");
        this.postalCode = page.locator("[data-test='postalCode']");
        this.continueButton = page.locator("[data-test='continue']");
        this.cancelButton = page.locator("[data-test='cancel']");
        this.error = page.locator("[data-test='error']");
    }

    public boolean isLoaded() {
        return title.isVisible() && title.textContent().contains("Checkout: Your Information");
    }

    public CheckoutInfoPage fillInfo(String first, String last, String zip) {
        firstName.fill(first);
        lastName.fill(last);
        postalCode.fill(zip);
        return this;
    }

    public void clickContinue() {
        continueButton.click();
    }

    public void cancel() {
        cancelButton.click();
    }

    public boolean isErrorDisplayed() {
        return error.isVisible();
    }

    public String getErrorText() {
        return error.textContent();
    }
}
