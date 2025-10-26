package StepDefinitions;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pagefactory.HomePage_PF;

public class SearchFlowWithInvalidCode {

	WebDriver driver = Hooks.driver; // driver instance from Hooks
	HomePage_PF homepage;

	// Define Steps :  Customer does a successful search for flights using a valid promotional Code and view successful use of code message

	@Given("Customer launch Mars Airlines UI page on chrome2")
	public void customer_launch_mars_airlines_ui_page_on_chrome() {
		driver.get("https://marsair.recruiting.thoughtworks.net/ClintonSim");
		homepage = new HomePage_PF(driver);
		System.out.println("Mars Airlines UI page launched successfully.");
	}

	@When("Customer clicks on Departing Dropdown list and selects July2")
	public void customer_clicks_on_departing_dropdown_list_and_selects_july() {
		homepage.selectDeparting();
	}

	@And("Customer clicks on Return  Dropdown list and selects December two years from now2")
	public void customer_clicks_on_return_dropdown_list_and_selects_december_two_years_from_now() {
		homepage.selectReturning();
	}

	@And("Customer enters a invalid code")
	public void customer_enters_a_valid_code () {
		homepage.customerEnterinvalidcode();

	}

	@And("Customer clicks on search2")
	public void customer_clicks_on_search() {
		homepage.clickSearch();
	}

	@Then("Customer sees invalid code message")
	public void customer_sees_successful_search_for_flights_message() {
		homepage.verifyUnsuccessfulcode();
	}

}
