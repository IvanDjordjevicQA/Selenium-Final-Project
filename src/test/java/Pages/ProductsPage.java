package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductsPage extends BaseTest {

    public ProductsPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement pageTitle;

    @FindBy(className = "shopping_cart_link")
    public WebElement cartLink;

    // A list, because the badge does not exist on the page when the cart is empty
    @FindBy(className = "shopping_cart_badge")
    public List<WebElement> cartBadge;

    // "Add to cart" buttons
    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    public WebElement addBackpackButton;

    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    public WebElement addBikeLightButton;

    @FindBy(id = "add-to-cart-sauce-labs-bolt-t-shirt")
    public WebElement addBoltTShirtButton;

    // "Remove" buttons (they replace the "Add to cart" buttons after clicking)
    @FindBy(id = "remove-sauce-labs-backpack")
    public WebElement removeBackpackButton;

    @FindBy(id = "remove-sauce-labs-backpack")
    public WebElement remove;

    //--------------------------------

    public String pageTitleText() {
        return pageTitle.getText();
    }

    public void clickOnAddBackpack() {
        addBackpackButton.click();
    }

    public void clickOnAddBikeLight() {
        addBikeLightButton.click();
    }

    public void clickOnAddBoltTShirt() {
        addBoltTShirtButton.click();
    }

    public boolean isRemoveBackpackButtonDisplayed() {
        return removeBackpackButton.isDisplayed();
    }

    public int cartItemCount() {
        if (cartBadge.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(cartBadge.get(0).getText());
    }

    public void clickOnCart() {
        cartLink.click();
    }

    public void removeFromCart() {
        remove.click();
    }
}