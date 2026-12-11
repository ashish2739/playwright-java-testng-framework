package com.automation.factory;

import com.automation.config.ConfigReader;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

/**
 * Owns the Playwright lifecycle. Everything is ThreadLocal so tests can run in parallel
 * with each thread getting its own isolated Playwright/Browser/Context/Page.
 */
public final class PlaywrightFactory {

    private static final ThreadLocal<Playwright> PLAYWRIGHT = new ThreadLocal<>();
    private static final ThreadLocal<Browser> BROWSER = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> CONTEXT = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE = new ThreadLocal<>();

    private PlaywrightFactory() {}

    public static void init() {
        Playwright playwright = Playwright.create();
        PLAYWRIGHT.set(playwright);

        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(ConfigReader.getBoolean("headless"))
                .setSlowMo(ConfigReader.getInt("slowMo"));

        String browserName = ConfigReader.get("browser").toLowerCase();
        Browser browser = switch (browserName) {
            case "chromium" -> playwright.chromium().launch(options);
            case "chrome" -> playwright.chromium().launch(options.setChannel("chrome"));
            case "edge" -> playwright.chromium().launch(options.setChannel("msedge"));
            case "firefox" -> playwright.firefox().launch(options);
            case "webkit" -> playwright.webkit().launch(options);
            default -> throw new IllegalArgumentException("Unsupported browser: " + browserName);
        };
        BROWSER.set(browser);

        BrowserContext context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(ConfigReader.getInt("viewportWidth"), ConfigReader.getInt("viewportHeight")));
        context.setDefaultTimeout(ConfigReader.getInt("defaultTimeoutMs"));
        CONTEXT.set(context);

        PAGE.set(context.newPage());
    }

    public static Page getPage() {
        return PAGE.get();
    }

    public static void tearDown() {
        if (PAGE.get() != null) PAGE.get().close();
        if (CONTEXT.get() != null) CONTEXT.get().close();
        if (BROWSER.get() != null) BROWSER.get().close();
        if (PLAYWRIGHT.get() != null) PLAYWRIGHT.get().close();
        PAGE.remove();
        CONTEXT.remove();
        BROWSER.remove();
        PLAYWRIGHT.remove();
    }
}
