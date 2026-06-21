package mission;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BasePage{
    // Webelements by locators
    @FindBy(id = "first-name")
    private WebElement txtFirstName;
    @FindBy(id = "last-name")
    private WebElement txtLastName;
    @FindBy(id = "postal-code")
    private WebElement txtPostalCode;
    @FindBy(id = "continue")
    private WebElement btnContinue;

    //Inititalize in the public constructor
    public CheckoutPage(){
        PageFactory.initElements(driver,this);
    }

    // Public methods
    public void enterFirstName(String firstName) {
        txtFirstName.clear();
        txtFirstName.sendKeys(firstName);
    }
    public void enterLastName(String lastName) {
        txtLastName.clear();
        txtLastName.sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        txtPostalCode.clear();
        txtPostalCode.sendKeys(postalCode);
    }

    public void clickContinueButton() {
        btnContinue.click();
    }
}

