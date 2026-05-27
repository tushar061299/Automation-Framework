package com.automation.utils;

import com.microsoft.playwright.Page;

import java.io.File;
import java.nio.file.Paths;

public class ScreenshotUtil {

    public static void captureScreenshot(
            Page page,
            String testName
    ) {

        try {

            File directory = new File("target/screenshots");

            if (!directory.exists()) {

                directory.mkdirs();

            }

            page.screenshot(
                    new Page.ScreenshotOptions()
                            .setPath(
                                    Paths.get(
                                            "target/screenshots/"
                                                    + testName
                                                    + ".png"
                                    )
                            )
                            .setFullPage(true)
            );

            System.out.println(
                    "Screenshot saved for failed test: "
                            + testName
            );

        } catch (Exception e) {

            System.out.println(
                    "Failed to capture screenshot: "
                            + e.getMessage()
            );

        }

    }

}