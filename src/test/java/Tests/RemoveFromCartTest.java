package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RemoveFromCartTest extends BaseTest {

    String backpack = "Sauce Labs Backpack";


    @BeforeMethod
    public void logIn() {
        logInWithValidUser();
    }

    @Test(priority = 1)
    public void userCanRemoveItemFromTheCart() {
        productsPage.clickOnAddBackpack();

        Assert.assertTrue(productsPage.isRemoveBackpackButtonDisplayed());
        Assert.assertEquals(productsPage.cartItemCount(), 1);

        productsPage.clickOnCart();

        productsPage.removeFromCart();
    }


}
