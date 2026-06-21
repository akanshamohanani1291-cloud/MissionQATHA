package mission;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class YourCartPage extends BasePage {
    // private web elements
    @FindBy(xpath = "//div[@data-test='item-quantity']")
    private List<WebElement> qtyCounts;
    @FindBy(id = "checkout")
    private WebElement btnCheckout;

    //initialize it in the public constructor
    public YourCartPage() {
        PageFactory.initElements(driver,this);
    }
    //public methods
    public boolean verifyQtyForAllItems(int expectedQty) {

        for (WebElement qty : qtyCounts) {

            int actualQty = Integer.parseInt(qty.getText().trim());

            if (actualQty != expectedQty) {
                return false;
            }
        }

        return true;
    }
    public void removeItemFromBasket(String itemName) {

        WebElement removeButton = driver.findElement(
                By.xpath("//div[text()='" + itemName + "']" +
                        "/ancestor::div[@class='cart_item']" +
                        "//button[contains(text(),'Remove')]")
        );

        removeButton.click();
    }
    public void clickCheckoutButton() {
        btnCheckout.click();
    }

}

