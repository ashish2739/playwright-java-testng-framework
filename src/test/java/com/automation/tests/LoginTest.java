package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.dataproviders.LoginDataProvider;
import com.automation.models.LoginData;
import com.automation.pages.InventoryPage;
import com.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = LoginDataProvider.class,
          description = "Data-driven login test (JSON)")
    public void verifyLogin(LoginData data) {
        performLoginAndVerify(data);
    }

    @Test(dataProvider = "loginDataExcel", dataProviderClass = LoginDataProvider.class,
          description = "Data-driven login test (Excel)")
    public void verifyLoginFromExcel(LoginData data) {
        performLoginAndVerify(data);
    }

    private void performLoginAndVerify(LoginData data) {
        LoginPage loginPage = new LoginPage(page).open(baseUrl);
        loginPage.login(data.getUsername(), data.getPassword());

        if (data.isExpectedSuccess()) {
            InventoryPage inventory = loginPage.goToInventory();
            Assert.assertTrue(inventory.isLoaded(), "Inventory page should load for: " + data.getDescription());
            Assert.assertTrue(inventory.getProductCount() > 0, "Products should be listed");
        } else {
            Assert.assertTrue(loginPage.isErrorDisplayed(), "Error should be shown for: " + data.getDescription());
            Assert.assertTrue(loginPage.getErrorText().contains(data.getExpectedError()),
                    "Unexpected error message: " + loginPage.getErrorText());
        }
    }
}
