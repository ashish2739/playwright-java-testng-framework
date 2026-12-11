package com.automation.base;

import com.automation.config.ConfigReader;
import com.automation.factory.PlaywrightFactory;
import com.automation.pages.InventoryPage;
import com.automation.pages.LoginPage;
import com.microsoft.playwright.Page;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected static final String BACKPACK = "Sauce Labs Backpack";
    protected static final String BIKE_LIGHT = "Sauce Labs Bike Light";

    protected Page page;
    protected String baseUrl;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        PlaywrightFactory.init();
        page = PlaywrightFactory.getPage();
        baseUrl = ConfigReader.get("baseUrl");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        PlaywrightFactory.tearDown();
    }

    /** Opens the site and logs in with the valid user from config.properties. */
    protected InventoryPage loginAsValidUser() {
        new LoginPage(page)
                .open(baseUrl)
                .login(ConfigReader.get("validUsername"), ConfigReader.get("validPassword"));
        return new InventoryPage(page);
    }
}
