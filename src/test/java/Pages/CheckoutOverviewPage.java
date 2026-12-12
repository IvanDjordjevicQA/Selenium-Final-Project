package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class CheckoutOverviewPage extends BaseTest {

    public CheckoutOverviewPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement pageTitle;

    @FindBy(className = "inventory_item_name")
    public List<WebElement> itemNames;

    @FindBy(className = "summary_subtotal_label")
    public WebElement itemTotalLabel;

    @FindBy(id = "finish")
    public WebElement finishButton;

    //--------------------------------

    public String pageTitleText() {
        return pageTitle.getText();
    }

    public List<String> overviewItemNames() {
        List<String> names = new ArrayList<>();
        for (WebElement name : itemNames) {
            names.add(name.getText());
        }
        return names;
    }

    public String itemTotalText() {
        return itemTotalLabel.getText();
    }

    public void clickOnFinish() {
        finishButton.click();
    }
}