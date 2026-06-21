package mission;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {
   private WebDriverWait wait;

    // declare private webelements
    @FindBy(id = "user-name")
    private WebElement userName;
    @FindBy(xpath = "//input[@id='password']")
    private WebElement passWord;
    @FindBy(id = "login-button")
    private WebElement loginButton;
    @FindBy(xpath = "//span[text()='Products']")
    private WebElement productsTitle;
    //Public constructor - initialize the webelements
    public HomePage(){
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);

    }
    // Public methods
    public void enterUsername(String username) {
        userName.sendKeys(username);
    }

    public void enterPassword(String password) {
        passWord.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public void login(String username, String password)  {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        wait.until(ExpectedConditions.visibilityOf(productsTitle));

    }

    public static void homePage() {
        driver.get(LoadProp.getProperty("url"));
    }
    public void removeItem(String itemName) {

        By removeBtn = By.xpath(
                "//div[text()='" + itemName + "']/ancestor::div[@class='cart_item']//button");

        driver.findElement(removeBtn).click();
    }

}
