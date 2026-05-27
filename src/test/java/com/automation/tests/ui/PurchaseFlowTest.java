package com.automation.tests.ui;

import com.automation.base.BaseTest;
import com.automation.pages.*;
import com.automation.retry.RetryAnalyzer;
import com.automation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class PurchaseFlowTest extends BaseTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void completePurchaseFlow() {

        // Login
        LoginPage loginPage = new LoginPage(page);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        // Inventory
        InventoryPage inventoryPage = new InventoryPage(page);

        inventoryPage.sortProductsLowToHigh();

        Assert.assertTrue(
                inventoryPage.isFirstProductLowestPrice()
        );

        List<String> selectedProducts =
                inventoryPage.getFirstTwoProductNames();

        inventoryPage.addFirstTwoProductsToCart();

        Assert.assertEquals(
                inventoryPage.getCartBadgeCount(),
                "2"
        );

        inventoryPage.clickCart();

        // Cart
        CartPage cartPage = new CartPage(page);

        List<String> cartProducts =
                cartPage.getCartProductNames();

        Assert.assertEquals(
                cartProducts,
                selectedProducts
        );

        cartPage.clickCheckout();

        // Checkout Step One
        CheckoutPage checkoutPage =
                new CheckoutPage(page);

        checkoutPage.fillCheckoutInformation(
                "Tushar",
                "Khandelwal",
                "342001"
        );

        checkoutPage.clickContinue();

        // Checkout Overview
        CheckoutOverviewPage overviewPage =
                new CheckoutOverviewPage(page);

        Assert.assertTrue(
                overviewPage.validateTotalCalculation()
        );

        overviewPage.clickFinish();

        // Order Confirmation
        OrderConfirmationPage confirmationPage =
                new OrderConfirmationPage(page);

        Assert.assertTrue(
                confirmationPage.getSuccessMessage()
                        .contains("Thank you")
        );

    }

}