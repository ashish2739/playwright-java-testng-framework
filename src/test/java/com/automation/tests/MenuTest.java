package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.InventoryPage;
import com.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MenuTest extends BaseTest {

    @Test(description = "MN01 - menu shows expected options")
    public void verifyMenuOptions() {
        InventoryPage inventory = loginAsValidUser();
        inventory.header.openMenu();
        var items = inventory.header.getMenuItemTexts();
        Assert.assertTrue(items.contains("All Items"));
        Assert.assertTrue(items.contains("About"));
        Assert.assertTrue(items.contains("Logout"));
        Assert.assertTrue(items.contains("Reset App State"));
    }

    @Test(description = "MN02 - logout returns to the login page")
    public void verifyLogout() {
        InventoryPage inventory = loginAsValidUser();
        inventory.header.logout();
        Assert.assertEquals(page.url().replaceAll("/$", ""), baseUrl.replaceAll("/$", ""));
        Assert.assertTrue(page.locator("[data-test='login-button']").isVisible());
    }

    @Test(description = "MN04 - reset app state clears the cart")
    public void verifyResetAppState() {
        InventoryPage inventory = loginAsValidUser().addToCart(BACKPACK);
        Assert.assertEquals(inventory.header.getCartCount(), 1);
        inventory.header.resetAppState();
        page.reload();
        Assert.assertEquals(inventory.header.getCartCount(), 0);
    }
}
