package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.ArrayList;
import java.util.List;

public class CartPage {

    private final Page page;

    // Locators
    private final String cartItems = ".inventory_item_name";
    private final String checkoutButton = "#checkout";

    public CartPage(Page page) {

        this.page = page;

    }

    public List<String> getCartProductNames() {

        List<String> productNames = new ArrayList<>();

        Locator items = page.locator(cartItems);

        int count = items.count();

        for (int i = 0; i < count; i++) {

            productNames.add(
                    items.nth(i).innerText()
            );

        }

        return productNames;

    }

    public void clickCheckout() {

        page.click(checkoutButton);

    }

}