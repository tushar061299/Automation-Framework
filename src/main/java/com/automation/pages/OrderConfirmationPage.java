package com.automation.pages;

import com.microsoft.playwright.Page;

public class OrderConfirmationPage {

    private final Page page;

    // Locators
    private final String successMessage = ".complete-header";

    public OrderConfirmationPage(Page page) {

        this.page = page;

    }

    public String getSuccessMessage() {

        return page.locator(successMessage).innerText();

    }

}