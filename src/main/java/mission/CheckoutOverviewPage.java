package mission;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CheckoutOverviewPage extends BasePage{
    //Webelements by locators
    @FindBy(className = "summary_subtotal_label")
    private WebElement lblItemTotal;
    @FindBy(className = "summary_tax_label")
    private WebElement lblTax;
    @FindBy(className = "inventory_item_price")
    private List<WebElement> itemPrices;

    //Initialize public constructor
    public CheckoutOverviewPage(){
        PageFactory.initElements(driver,this);
    }
    //Methods
    public double getDisplayedItemTotal() {

        String totalText = lblItemTotal.getText()
                .replace("Item total: $", "")
                .trim();

        return Double.parseDouble(totalText);
    }
    public double getDisplayedTaxAmount() {

        String taxText = lblTax.getText()
                .replace("Tax: $", "")
                .trim();

        return Double.parseDouble(taxText);
    }
    public boolean isTaxCalculatedCorrectly(double taxPercentage) {

        double itemTotal = getDisplayedItemTotal();
        double displayedTax = getDisplayedTaxAmount();

        double expectedTax =
                Math.round(itemTotal * (taxPercentage / 100) * 100.0) / 100.0;

        return expectedTax == displayedTax;
    }
    public double calculateSumOfAllItems() {

        double total = 0.0;

        for (WebElement price : itemPrices) {

            String priceText = price.getText()
                    .replace("$", "")
                    .trim();

            total += Double.parseDouble(priceText);
        }

        return total;
    }

}
