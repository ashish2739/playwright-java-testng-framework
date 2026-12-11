package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.CartPage;
import com.automation.pages.CheckoutInfoPage;
import com.automation.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test(description = "CT01 - added items appear in the cart")
    public void verifyAddedItemsInCart() {
        InventoryPage inventory = loginAsValidUser().addToCart(BACKPACK).addToCart(BIKE_LIGHT);
        inventory.header.openCart();

        CartPage cart = new CartPage(page);
        Assert.assertTrue(cart.isLoaded());
        Assert.assertEquals(cart.getItemCount(), 2);
        Assert.assertTrue(cart.getItemNames().contains(BACKPACK));
        Assert.assertTrue(cart.getItemNames().contains(BIKE_LIGHT));
    }

    @Test(description = "CT02 / CT03 - remove an item and badge updates")
    public void verifyRemoveItemFromCart() {
        InventoryPage inventory = loginAsValidUser().addToCart(BACKPACK).addToCart(BIKE_LIGHT);
        inventory.header.openCart();

        CartPage cart = new CartPage(page);
        cart.removeItem(BACKPACK);
        Assert.assertEquals(cart.getItemCount(), 1);
        Assert.assertEquals(cart.header.getCartCount(), 1);
        Assert.assertFalse(cart.getItemNames().contains(BACKPACK));
    }

    @Test(description = "CT04 - continue shopping returns to inventory")
    public void verifyContinueShopping() {
        InventoryPage inventory = loginAsValidUser();
        inventory.header.openCart();

        new CartPage(page).continueShopping();
        Assert.assertTrue(inventory.isLoaded());
    }

    @Test(description = "CT05 - cart persists after navigating away")
    public void verifyCartPersists() {
        InventoryPage inventory = loginAsValidUser().addToCart(BACKPACK);
        inventory.header.openCart();
        new CartPage(page).continueShopping();

        Assert.assertEquals(inventory.header.getCartCount(), 1);
        inventory.header.openCart();
        Assert.assertEquals(new CartPage(page).getItemCount(), 1);
    }

    @Test(description = "CT06 - checkout opens the information page")
    public void verifyCheckoutButton() {
        InventoryPage inventory = loginAsValidUser().addToCart(BACKPACK);
        inventory.header.openCart();
        new CartPage(page).checkout();

        Assert.assertTrue(new CheckoutInfoPage(page).isLoaded());
    }
}
