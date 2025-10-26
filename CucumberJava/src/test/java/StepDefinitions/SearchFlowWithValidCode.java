package StepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pagefactory.HomePage_PF;

public class SearchFlowWithValidCode {

	WebDriver driver = Hooks.driver; // driver instance from Hooks
	HomePage_PF homepage;

	//Define Steps :  Customer does a successful search for flights to verify success search message

	@Given("Customer launch Mars Airlines UI page on chrome")
	public void customer_launch_mars_airlines_ui_page_on_chrome() {
		driver.get("https://marsair.recruiting.thoughtworks.net/ClintonSim");
		homepage = new HomePage_PF(driver);

	}

	@When("Customer clicks on Departing Dropdown list and selects July")
	public void customer_clicks_on_departing_dropdown_list_and_selects_july() {
		homepage.selectDeparting();
	}

	@And("Customer clicks on Return  Dropdown list and selects December two years from now")
	public void customer_clicks_on_return_dropdown_list_and_selects_december_two_years_from_now() {
		homepage.selectReturning();
	}

	@And("Customer enters a valid code")
	public void customer_enters_a_valid_code () {
		homepage.customerEntervalidcode();

	}

	@And("Customer clicks on search")
	public void customer_clicks_on_search() {
		homepage.clickSearch();
	}

	@Then("Customer sees successful search for flights message and promo code applied message")
	public void customer_sees_successful_search_for_flights_message() {
		homepage.verifySuccessMessage();
		homepage.verifySuccessuseofpromocode();
	}

}

