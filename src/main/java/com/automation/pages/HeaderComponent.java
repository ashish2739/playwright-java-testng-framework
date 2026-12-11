package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

/** Shared header + burger menu, present on every page after login. */
public class HeaderComponent {

    private final Locator menuButton;
    private final Locator logoutLink;
    private final Locator resetLink;
    private final Locator allItemsLink;
    private final Locator cartLink;
    private final Locator cartBadge;
    private final Locator menuItems;

    public HeaderComponent(Page page) {
        this.menuButton = page.locator("#react-burger-menu-btn");
        this.logoutLink = page.locator("[data-test='logout-sidebar-link']");
        this.resetLink = page.locator("[data-test='reset-sidebar-link']");
        this.allItemsLink = page.locator("[data-test='inventory-sidebar-link']");
        this.cartLink = page.locator("[data-test='shopping-cart-link']");
        this.cartBadge = page.locator("[data-test='shopping-cart-badge']");
        this.menuItems = page.locator(".bm-item-list a");
    }

    public void openMenu() {
        menuButton.click();
        logoutLink.waitFor();
    }

    public void logout() {
        openMenu();
        logoutLink.click();
    }

    public void resetAppState() {
        openMenu();
        resetLink.click();
    }

    public void goToAllItems() {
        openMenu();
        allItemsLink.click();
    }

    public java.util.List<String> getMenuItemTexts() {
        return menuItems.allInnerTexts();
    }

    public void openCart() {
        cartLink.click();
    }

    /** Returns 0 when the badge is not displayed. */
    public int getCartCount() {
        return cartBadge.isVisible() ? Integer.parseInt(cartBadge.textContent().trim()) : 0;
    }
}
