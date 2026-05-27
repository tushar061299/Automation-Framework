package com.automation.pages;

import com.microsoft.playwright.Page;

public class CheckoutPage {

    private final Page page;

    // Locators
    private final String firstNameInput = "#first-name";
    private final String lastNameInput = "#last-name";
    private final String zipCodeInput = "#postal-code";
    private final String continueButton = "#continue";

    public CheckoutPage(Page page) {

        this.page = page;

    }

    public void fillCheckoutInformation(
            String firstName,
            String lastName,
            String zipCode
    ) {

        page.fill(firstNameInput, firstName);
        page.fill(lastNameInput, lastName);
        page.fill(zipCodeInput, zipCode);

    }

    public void clickContinue() {

        page.click(continueButton);

    }

}