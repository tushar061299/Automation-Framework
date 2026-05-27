package com.automation.pages;

import com.microsoft.playwright.Page;

public class CheckoutOverviewPage {

    private final Page page;

    // Locators
    private final String itemTotalLabel = ".summary_subtotal_label";
    private final String taxLabel = ".summary_tax_label";
    private final String totalLabel = ".summary_total_label";
    private final String finishButton = "#finish";

    public CheckoutOverviewPage(Page page) {

        this.page = page;

    }

    public double getItemTotal() {

        String text = page.locator(itemTotalLabel)
                .innerText()
                .replace("Item total: $", "");

        return Double.parseDouble(text);

    }

    public double getTax() {

        String text = page.locator(taxLabel)
                .innerText()
                .replace("Tax: $", "");

        return Double.parseDouble(text);

    }

    public double getGrandTotal() {

        String text = page.locator(totalLabel)
                .innerText()
                .replace("Total: $", "");

        return Double.parseDouble(text);

    }

    public boolean validateTotalCalculation() {

        double expected = getItemTotal() + getTax();

        double actual = getGrandTotal();

        return Math.abs(expected - actual) < 0.01;

    }

    public void clickFinish() {

        page.click(finishButton);

    }

}