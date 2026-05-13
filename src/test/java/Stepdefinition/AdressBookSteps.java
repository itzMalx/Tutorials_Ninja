package Stepdefinition;

import java.util.Map;

import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.Addresspage;
import Utils.Base;

public class AdressBookSteps extends Base {

    Addresspage addressPage;

    @Given("User logs into the application")
    public void user_logs_into_the_application() {

        addressPage = new Addresspage(driver);

        addressPage.loginApplication();

        addressPage.navigateToAddressBook();
    }

    @When("User enters address details")
    public void user_enters_address_details(DataTable dataTable) {

        Map<String, String> data = dataTable.asMap(String.class, String.class);

        addressPage.fillAddressForm(

                data.get("firstname"),
                data.get("lastname"),
                data.get("address1"),
                data.get("city"),
                data.get("postcode"),
                data.get("country"),
                data.get("region")
        );
    }

    @Then("Address should be added successfully")
    public void address_should_be_added_successfully() {

        Assert.assertTrue(addressPage.verifyAddressAdded());
    }
}