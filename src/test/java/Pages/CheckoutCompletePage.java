package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutCompletePage extends BaseTest {

    public CheckoutCompletePage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement pageTitle;

    @FindBy(className = "complete-header")
    public WebElement confirmationHeader;

    @FindBy(id = "back-to-products")
    public WebElement backHomeButton;

    //--------------------------------

    public String pageTitleText() {
        return pageTitle.getText();
    }

    public String confirmationText() {
        return confirmationHeader.getText();
    }

    public void clickOnBackHome() {
        backHomeButton.click();
    }
}