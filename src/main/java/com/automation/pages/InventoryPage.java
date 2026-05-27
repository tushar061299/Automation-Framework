package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryPage {

    private final Page page;

    // Locators
    private final String productSortDropdown = ".product_sort_container";
    private final String inventoryItems = ".inventory_item";
    private final String inventoryItemPrices = ".inventory_item_price";
    private final String addToCartButtons = "button.btn_inventory";
    private final String cartBadge = ".shopping_cart_badge";
    private final String cartIcon = ".shopping_cart_link";

    public InventoryPage(Page page) {

        this.page = page;

    }

    // Actions
    public void sortProductsLowToHigh() {

        page.selectOption(productSortDropdown, "lohi");

    }

    public boolean isFirstProductLowestPrice() {

        List<Double> prices = new ArrayList<>();

        Locator priceElements = page.locator(inventoryItemPrices);

        int count = priceElements.count();

        for (int i = 0; i < count; i++) {

            String priceText = priceElements.nth(i).innerText()
                    .replace("$", "");

            prices.add(Double.parseDouble(priceText));

        }

        List<Double> sortedPrices = new ArrayList<>(prices);

        Collections.sort(sortedPrices);

        return prices.equals(sortedPrices);

    }

    public void addFirstTwoProductsToCart() {

        Locator addButtons = page.locator(addToCartButtons);

        addButtons.nth(0).click();
        addButtons.nth(1).click();

    }

    public List<String> getFirstTwoProductNames() {

        List<String> productNames = new ArrayList<>();

        Locator items = page.locator(".inventory_item_name");

        productNames.add(items.nth(0).innerText());
        productNames.add(items.nth(1).innerText());

        return productNames;

    }

    public String getCartBadgeCount() {

        return page.locator(cartBadge).innerText();

    }

    public void clickCart() {

        page.click(cartIcon);

    }

}