package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BaseTest {

    public CartPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement pageTitle;

    @FindBy(className = "cart_item")
    public List<WebElement> cartItems;

    @FindBy(className = "inventory_item_name")
    public List<WebElement> cartItemNames;

    @FindBy(id = "checkout")
    public WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    public WebElement continueShoppingButton;



    //--------------------------------

    public String pageTitleText() {
        return pageTitle.getText();
    }

    public int numberOfItemsInCart() {
        return cartItems.size();
    }

    public List<String> itemNames() {
        List<String> names = new ArrayList<>();
        for (WebElement name : cartItemNames) {
            names.add(name.getText());
        }
        return names;
    }

    public void clickOnCheckout() {
        checkoutButton.click();
    }

    public void clickOnContinueShopping() {
        continueShoppingButton.click();
    }


}