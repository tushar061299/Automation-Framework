package com.automation.base;

import com.automation.utils.ConfigReader;
import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;
    public static Page staticPage;

    @BeforeMethod
    public void setUp() {

        playwright = Playwright.create();

        String browserType = ConfigReader.getProperty("browser");

        switch (browserType.toLowerCase()) {

            case "firefox":

                browser = playwright.firefox().launch(
                        new BrowserType.LaunchOptions().setHeadless(false)
                );

                break;

            case "webkit":

                browser = playwright.webkit().launch(
                        new BrowserType.LaunchOptions().setHeadless(false)
                );

                break;

            default:

                browser = playwright.chromium().launch(
                        new BrowserType.LaunchOptions().setHeadless(false)
                );

        }

        context = browser.newContext();

        page = context.newPage();
        staticPage = page;

        page.navigate(
                ConfigReader.getProperty("base.url")
        );

    }

    @AfterMethod
    public void tearDown() {

        try {

            if (page != null) {
                page.close();
            }

            if (context != null) {
                context.close();
            }

            if (browser != null) {
                browser.close();
            }

            if (playwright != null) {
                playwright.close();
            }

        } catch (Exception e) {

            System.out.println(
                    "Cleanup Error: " + e.getMessage()
            );

        }

    }
}