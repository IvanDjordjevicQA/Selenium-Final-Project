package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void userCanLogIn() {
        logInWithValidUser();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(productsPage.pageTitleText(), "Products");
    }

    @Test(priority = 2)
    public void userCanLogOut() {
        logInWithValidUser();
        Assert.assertEquals(productsPage.pageTitleText(), "Products");

        sidebarPage.logOut();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }
}