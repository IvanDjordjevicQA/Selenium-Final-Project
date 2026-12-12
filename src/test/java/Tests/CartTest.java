package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Arrays;

public class CartTest extends BaseTest {

    String backpack = "Sauce Labs Backpack";
    String bikeLight = "Sauce Labs Bike Light";
    String boltTShirt = "Sauce Labs Bolt T-Shirt";

    // Runs after BaseTest.pageSetUp() (parent @BeforeMethod runs first)
    @BeforeMethod
    public void logIn() {
        logInWithValidUser();
    }

    @Test(priority = 1)
    public void userCanAddOneItemToCart() throws InterruptedException {
        productsPage.clickOnAddBackpack();

        Assert.assertTrue(productsPage.isRemoveBackpackButtonDisplayed());
        Assert.assertEquals(productsPage.cartItemCount(), 1);

        productsPage.clickOnCart();

        Thread.sleep(3000);

        Assert.assertEquals(cartPage.pageTitleText(), "Your Cart");
        Assert.assertEquals(cartPage.numberOfItemsInCart(), 1);
        Assert.assertEquals(cartPage.itemNames(), Arrays.asList(backpack));
    }

    @Test(priority = 2)
    public void userCanAddMultipleItemsToCart() {
        productsPage.clickOnAddBackpack();
        productsPage.clickOnAddBikeLight();
        productsPage.clickOnAddBoltTShirt();

        Assert.assertEquals(productsPage.cartItemCount(), 3);

        productsPage.clickOnCart();

        Assert.assertEquals(cartPage.numberOfItemsInCart(), 3);
        Assert.assertEquals(cartPage.itemNames(), Arrays.asList(backpack, bikeLight, boltTShirt));
    }
}