package Base;

import Pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    public static WebDriver driver;

    public LoginPage loginPage;
    public ProductsPage productsPage;
    public SidebarPage sidebarPage;
    public CartPage cartPage;
    public CheckoutInfoPage checkoutInfoPage;
    public CheckoutOverviewPage checkoutOverviewPage;
    public CheckoutCompletePage checkoutCompletePage;

    // Public demo credentials listed on saucedemo.com
    public static final String valid_username = "standard_user";
    public static final String valid_password = "secret_sauce";

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeMethod
    public void pageSetUp() {
        // Incognito mode keeps Chrome's popups away
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");


        loginPage = new LoginPage();
        productsPage = new ProductsPage();
        sidebarPage = new SidebarPage();
        cartPage = new CartPage();
        checkoutInfoPage = new CheckoutInfoPage();
        checkoutOverviewPage = new CheckoutOverviewPage();
        checkoutCompletePage = new CheckoutCompletePage();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    // Helper used by every test that needs a logged-in user
    public void logInWithValidUser() {
        loginPage.inputUsername(valid_username);
        loginPage.inputPassword(valid_password);
        loginPage.clickOnLoginButton();
    }
}