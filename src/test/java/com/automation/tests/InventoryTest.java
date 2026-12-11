package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.InventoryPage;
import com.automation.pages.ProductDetailsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryTest extends BaseTest {

    @Test(description = "IN01 - six products are displayed")
    public void verifySixProductsDisplayed() {
        InventoryPage inventory = loginAsValidUser();
        Assert.assertTrue(inventory.isLoaded());
        Assert.assertEquals(inventory.getProductCount(), 6);
    }

    @Test(description = "IN03 - sort by name A to Z")
    public void verifySortNameAscending() {
        InventoryPage inventory = loginAsValidUser().sortBy("az");
        List<String> actual = inventory.getProductNames();
        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected);
    }

    @Test(description = "IN04 - sort by name Z to A")
    public void verifySortNameDescending() {
        InventoryPage inventory = loginAsValidUser().sortBy("za");
        List<String> actual = inventory.getProductNames();
        List<String> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());
        Assert.assertEquals(actual, expected);
    }

    @Test(description = "IN05 - sort by price low to high")
    public void verifySortPriceAscending() {
        InventoryPage inventory = loginAsValidUser().sortBy("lohi");
        List<Double> actual = inventory.getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected);
    }

    @Test(description = "IN06 - sort by price high to low")
    public void verifySortPriceDescending() {
        InventoryPage inventory = loginAsValidUser().sortBy("hilo");
        List<Double> actual = inventory.getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());
        Assert.assertEquals(actual, expected);
    }

    @Test(description = "IN07 - add to cart turns the button into Remove")
    public void verifyAddToCartChangesButton() {
        InventoryPage inventory = loginAsValidUser().addToCart(BACKPACK);
        Assert.assertTrue(inventory.isRemoveButtonVisible(BACKPACK));
        Assert.assertFalse(inventory.isAddButtonVisible(BACKPACK));
    }

    @Test(description = "IN08 - cart badge count increases")
    public void verifyCartBadgeCount() {
        InventoryPage inventory = loginAsValidUser();
        Assert.assertEquals(inventory.header.getCartCount(), 0);
        inventory.addToCart(BACKPACK).addToCart(BIKE_LIGHT);
        Assert.assertEquals(inventory.header.getCartCount(), 2);
    }

    @Test(description = "IN09 / PD01 - product details match inventory")
    public void verifyProductDetailsMatchInventory() {
        InventoryPage inventory = loginAsValidUser();
        String name = inventory.getFirstProductName();
        String price = inventory.getFirstProductPriceText();

        inventory.openProduct(name);
        ProductDetailsPage details = new ProductDetailsPage(page);
        Assert.assertEquals(details.getName(), name);
        Assert.assertEquals(details.getPriceText(), price);
        Assert.assertFalse(details.getDescription().isBlank());
    }

    @Test(description = "PD02 / PD03 - add from details page and go back")
    public void verifyAddFromDetailsAndBack() {
        InventoryPage inventory = loginAsValidUser();
        inventory.openProduct(BACKPACK);

        ProductDetailsPage details = new ProductDetailsPage(page);
        details.addToCart();
        Assert.assertTrue(details.isRemoveVisible());
        Assert.assertEquals(details.header.getCartCount(), 1);

        details.backToProducts();
        Assert.assertTrue(inventory.isLoaded());
    }
}
