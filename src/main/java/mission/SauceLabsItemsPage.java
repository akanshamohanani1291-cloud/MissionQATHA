package mission;

import io.cucumber.java.en.And;
import junit.framework.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class SauceLabsItemsPage extends BasePage {
    //declare private webelements
    @FindBy(xpath = "//div[@class='inventory_item']")
    private List<WebElement> inventoryItems;
    @FindBy(xpath = "//span[@data-test='shopping-cart-badge']")
    private WebElement shoppingCartBadge;
    @FindBy (xpath = "//a[@data-test='shopping-cart-link']")
    private WebElement carticon;

    //Initialize in the public constructor
    public SauceLabsItemsPage(){
        PageFactory.initElements(driver,this);
    }

    // public methods
    public void addItemToBasket(String itemName) {

        WebElement addToCartButton = driver.findElement(
                By.xpath("//div[text()='" + itemName + "']" +
                        "/ancestor::div[@class='inventory_item']" +
                        "//button")
        );

        addToCartButton.click();
    }
    public void addItemsToBasket(List<String> items) {

        for (String item : items) {
            addItemToBasket(item);
        }
    }


    public void clickOnCartIcon()
    {
        carticon.click();
    }

    public int getCartItemCount() {

        return Integer.parseInt(
                shoppingCartBadge.getText().trim());
    }
}
