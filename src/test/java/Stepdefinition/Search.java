package Stepdefinition;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.SearchPage;
import Utils.Base;

public class Search extends Base {

    SearchPage searchPage;

    boolean actualResult;

    @Given("User opens the application")
    public void user_opens_the_application() {

        searchPage = new SearchPage(driver);
    }

    @When("User searches for {string}")
    public void user_searches_for(String keyword) {

        searchPage.enterSearch(keyword);

        searchPage.clickSearch();

        actualResult = searchPage.isProductDisplayed();
    }

    @Then("Search result should {string}")
    public void search_result_should(String resultStatus) {

        if(resultStatus.equalsIgnoreCase("contain")) {

            Assert.assertTrue(actualResult);

        } else if(resultStatus.equalsIgnoreCase("not contain")) {

            Assert.assertFalse(actualResult);
        }
    }
}