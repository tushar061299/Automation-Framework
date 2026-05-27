package com.automation.listeners;

import com.automation.base.BaseTest;
import com.automation.utils.ScreenshotUtil;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        if (BaseTest.staticPage != null) {

            ScreenshotUtil.captureScreenshot(
                    BaseTest.staticPage,
                    result.getName()
            );

        }

    }

}