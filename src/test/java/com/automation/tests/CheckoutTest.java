package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.dataproviders.CheckoutDataProvider;
import com.automation.models.CheckoutData;
import com.automation.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    private CheckoutInfoPage goToCheckoutInfo() {
        InventoryPage inventory = loginAsValidUser().addToCart(BACKPACK).addToCart(BIKE_LIGHT);
        inventory.header.openCart();
        new CartPage(page).checkout();
        return new CheckoutInfoPage(page);
    }

    @Test(dataProvider = "checkoutData", dataProviderClass = CheckoutDataProvider.class,
          description = "CO01-CO04 - data-driven checkout information validation")
    public void verifyCheckoutInformation(CheckoutData data) {
        CheckoutInfoPage info = goToCheckoutInfo();
        info.fillInfo(data.getFirstName(), data.getLastName(), data.getPostalCode()).clickContinue();

        if (data.isExpectedSuccess()) {
            Assert.assertTrue(new CheckoutOverviewPage(page).isLoaded(), "Overview should load");
        } else {
            Assert.assertTrue(info.isErrorDisplayed(), "Error should show for: " + data.getDescription());
            Assert.assertTrue(info.getErrorText().contains(data.getExpectedError()),
                    "Unexpected error: " + info.getErrorText());
        }
    }

    @Test(description = "CO05 / CO06 - overview items and totals are correct")
    public void verifyOverviewTotals() {
        goToCheckoutInfo().fillInfo("Ashish", "Ambi", "411001").clickContinue();

        CheckoutOverviewPage overview = new CheckoutOverviewPage(page);
        Assert.assertTrue(overview.isLoaded());
        Assert.assertTrue(overview.getItemNames().contains(BACKPACK));
        Assert.assertTrue(overview.getItemNames().contains(BIKE_LIGHT));
        Assert.assertEquals(overview.getSubtotal(), overview.getSumOfItemPrices(), 0.01);
        Assert.assertEquals(overview.getTotal(), overview.getSubtotal() + overview.getTax(), 0.01);
    }

    @Test(description = "CO08 - cancel returns to the cart")
    public void verifyCancelReturnsToCart() {
        goToCheckoutInfo().cancel();
        Assert.assertTrue(new CartPage(page).isLoaded());
    }
}
