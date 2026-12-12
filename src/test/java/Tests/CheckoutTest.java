package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Arrays;

public class CheckoutTest extends BaseTest {

    String backpack = "Sauce Labs Backpack";
    String bikeLight = "Sauce Labs Bike Light";

    String firstName = "Ivan";
    String lastName = "Djordjevic";
    String postalCode = "18000";

    @BeforeMethod
    public void logInAndAddItems() {
        logInWithValidUser();
        productsPage.clickOnAddBackpack();
        productsPage.clickOnAddBikeLight();
        productsPage.clickOnCart();
    }

    @Test(priority = 1)
    public void userCanEnterCredentialsForPurchase() throws InterruptedException {
        cartPage.clickOnCheckout();

        Thread.sleep(3000);

        Assert.assertEquals(checkoutInfoPage.pageTitleText(), "Checkout: Your Information");

        checkoutInfoPage.fillInUserInfo(firstName, lastName, postalCode);
        checkoutInfoPage.clickOnContinue();

        Assert.assertEquals(checkoutOverviewPage.pageTitleText(), "Checkout: Overview");
        Assert.assertEquals(checkoutOverviewPage.overviewItemNames(), Arrays.asList(backpack, bikeLight));
    }

    @Test(priority = 2)
    public void userCanMakeFullPurchase() {
        cartPage.clickOnCheckout();
        checkoutInfoPage.fillInUserInfo(firstName, lastName, postalCode);
        checkoutInfoPage.clickOnContinue();

        // Backpack 29.99 + Bike Light 9.99 = 39.98
        Assert.assertEquals(checkoutOverviewPage.itemTotalText(), "Item total: $39.98");

        checkoutOverviewPage.clickOnFinish();

        Assert.assertEquals(checkoutCompletePage.pageTitleText(), "Checkout: Complete!");
        Assert.assertEquals(checkoutCompletePage.confirmationText(), "Thank you for your order!");

        checkoutCompletePage.clickOnBackHome();
        Assert.assertEquals(productsPage.pageTitleText(), "Products");
        Assert.assertEquals(productsPage.cartItemCount(), 0);
    }
}