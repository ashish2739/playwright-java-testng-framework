package com.automation.listeners;

import com.automation.config.ConfigReader;
import com.automation.factory.PlaywrightFactory;
import com.microsoft.playwright.Page;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Path;
import java.nio.file.Paths;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Page page = PlaywrightFactory.getPage();
        if (page != null && ConfigReader.getBoolean("screenshotOnFailure")) {
            String name = result.getMethod().getMethodName() + "_" + System.currentTimeMillis() + ".png";
            Path path = Paths.get("target", "screenshots", name);
            page.screenshot(new Page.ScreenshotOptions().setPath(path).setFullPage(true));
            System.out.println("Screenshot saved: " + path.toAbsolutePath());
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("START: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("PASS : " + result.getMethod().getMethodName());
    }
}
