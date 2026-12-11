package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class E2ETest extends BaseTest {

    @Test(description = "E2E01 - login, add 2 items, checkout, confirm order, logout")
    public void verifyCompleteOrderFlow() {
        InventoryPage inventory = loginAsValidUser().addToCart(BACKPACK).addToCart(BIKE_LIGHT);
        Assert.assertEquals(inventory.header.getCartCount(), 2);

        inventory.header.openCart();
        CartPage cart = new CartPage(page);
        Assert.assertEquals(cart.getItemCount(), 2);
        cart.checkout();

        new CheckoutInfoPage(page).fillInfo("Ashish", "Ambi", "411001").clickContinue();

        CheckoutOverviewPage overview = new CheckoutOverviewPage(page);
        Assert.assertEquals(overview.getTotal(), overview.getSubtotal() + overview.getTax(), 0.01);
        overview.finish();

        CheckoutCompletePage complete = new CheckoutCompletePage(page);
        Assert.assertEquals(complete.getHeaderText(), "Thank you for your order!");
        complete.backHome();
        Assert.assertEquals(inventory.header.getCartCount(), 0);

        inventory.header.logout();
        Assert.assertTrue(page.locator("[data-test='login-button']").isVisible());
    }

    @Test(description = "E2E02 - add then remove leaves an empty cart")
    public void verifyAddAndRemoveItem() {
        InventoryPage inventory = loginAsValidUser().addToCart(BACKPACK);
        inventory.header.openCart();
        CartPage cart = new CartPage(page);
        cart.removeItem(BACKPACK);
        Assert.assertEquals(cart.getItemCount(), 0);
        Assert.assertEquals(cart.header.getCartCount(), 0);
    }
}
