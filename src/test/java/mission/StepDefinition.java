package mission;


import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class StepDefinition {
    HomePage homePage = new HomePage();
    SauceLabsItemsPage sauceLabsItemsPage = new SauceLabsItemsPage();
    YourCartPage yourCartPage = new YourCartPage();
    CheckoutPage checkoutPage = new CheckoutPage();
    CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage();




    @Given("^I am on the home page$")
    public void iAmOnTheHomePage() {
        HomePage.homePage();
    }

    @Given("I login in with the following details")
    public void i_login_in_with_the_following_details(DataTable dataTable) {

        List<Map<String, String>> loginData = dataTable.asMaps(String.class, String.class);

        String username = loginData.get(0).get("userName");
        String password = loginData.get(0).get("Password");
        homePage.login(username, password);

    }
    @And("I add the following items to the basket")
    public void iAddTheFollowingItemsToTheBasket(DataTable dataTable) {

        List<String> items = dataTable.asList(String.class);

        sauceLabsItemsPage.addItemsToBasket(items);
    }
    @Given("I should see {int} items added to the shopping cart")
    public void iShouldSeeItemsAddedToTheShoppingCart(int expectedCount) {

        int actualCount = sauceLabsItemsPage.getCartItemCount();

        assertEquals(
                actualCount,
                expectedCount,
                "Incorrect number of items added to the shopping cart."
        );
    }

    @Given("I  should see {int} items added to the shopping cart")
    public void i_should_see_items_added_to_the_shopping_cart(int int1) {
        int actualCount = sauceLabsItemsPage.getCartItemCount();

        assertEquals(
                actualCount,
                int1,
                "Incorrect number of items added to the shopping cart."
        );
    }

    @And("I click on the shopping cart")
    public void iClickOnTheShoppingCart() {
        sauceLabsItemsPage.clickOnCartIcon();
    }

    @And("I verify that the QTY count for each item should be {int}")
    public void iVerifyThatTheQtyCountForEachItemShouldBe(int expectedQty) {

            assertTrue(
                    yourCartPage.verifyQtyForAllItems(expectedQty),
                    "One or more items have an incorrect quantity."
            );
        }
    @And("I remove the following item:")
    public void iRemoveTheFollowingItem(DataTable dataTable) {

        List<String> items = dataTable.asList(String.class);

        for (String item : items) {
            yourCartPage.removeItemFromBasket(item);
        }
    }
        @And("I click on the CHECKOUT button")
        public void iClickOnTheCheckoutButton() {
            yourCartPage.clickCheckoutButton();
        }

    @And("I type {string} for First Name")
    public void iTypeForFirstName(String firstName) {
        checkoutPage.enterFirstName(firstName);
    }

    @And("I type {string} for Last Name")
    public void iTypeForLastName(String lastName) {
        checkoutPage.enterLastName(lastName);
    }

    @Given("I type {string} for ZIP\\/Postal Code")
    public void i_type_for_zip_postal_code(String string) {
        checkoutPage.enterPostalCode(string);
    }
    @When("I click on the CONTINUE button")
    public void iClickOnTheContinueButton() {
        checkoutPage.clickContinueButton();

    }
    @Then("Item total will be equal to the total of items on the list")
    public void itemTotalWillBeEqualToTheTotalOfItemsOnTheList() {

        double expectedTotal = checkoutOverviewPage.calculateSumOfAllItems();
        double actualTotal = checkoutOverviewPage.getDisplayedItemTotal();

        assertEquals(
                actualTotal,
                expectedTotal,
                "Displayed item total does not match the sum of all items."
        );
    }

    @And("a Tax rate of {int} % is applied to the total")
    public void aTaxRateOfIsAppliedToTheTotal(int taxRate) {

        assertTrue(
                checkoutOverviewPage.isTaxCalculatedCorrectly(taxRate),
                "Incorrect tax amount displayed."
        );
    }
        @Given("^I get the default list of users for on 1st page$")
    public void iGetTheDefaultListofusers() {
    }

    @When("I get the list of all users within every page")
    public void iGetTheListOfAllUsers() {
    }

    @Then("I should see total users count equals the number of user ids")
    public void iShouldMatchTotalCount() {

    }

    @Given("I make a search for user (.*)")
    public void iMakeASearchForUser(String sUserID) {

    }

    @Then("I should see the following user data")
    public void IShouldSeeFollowingUserData(DataTable dt) {
    }

    @Then("I receive error code (.*) in response")
    public void iReceiveErrorCodeInResponse(int responseCode) {

    }

    @Given("I create a user with following (.*) (.*)")
    public void iCreateUserWithFollowing(String sUsername, String sJob) {
    }

    @Then("response should contain the following data")
    public void iReceiveErrorCodeInResponse(DataTable dt) {

    }

    @Given("I login unsuccessfully with the following data")
    public void iLoginSuccesfullyWithFollowingData(DataTable dt) {

    }

    @Given("^I wait for the user list to load$")
    public void iWaitForUserListToLoad() {

    }

    @Then("I should see that every user has a unique id")
    public void iShouldSeeThatEveryUserHasAUniqueID() {

        // Please not that we need to check all values are unique in the list.
    }

    @Then("^I should get a response code of (\\d+)$")
    public void iShouldGetAResponseCodeOf(int responseCode) {
    }

    @And("^I should see the following response message:$")
    public void iShouldSeeTheFollowingResponseMessage() {
    }

}
