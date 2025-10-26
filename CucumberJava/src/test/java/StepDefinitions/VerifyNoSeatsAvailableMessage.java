package StepDefinitions;

import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.*;
import pagefactory.HomePage_PF;

public class VerifyNoSeatsAvailableMessage {
	
	WebDriver driver = Hooks.driver;
	HomePage_PF homepage;

	@Given("Customer launch Mars Airlines UI page on chrome3")
	public void customer_launch_mars_airlines_ui_page_on_chrome() {
		driver.get("https://marsair.recruiting.thoughtworks.net/ClintonSim");
		homepage = new HomePage_PF(driver);
		System.out.println("Mars Airlines UI page launched successfully.");
	}

	@When("Customer clicks on Departing Dropdown list and selects July3")
	public void customer_clicks_on_departing_dropdown_list_and_selects_july3() {
		homepage.selectDeparting();
	}

	@And("Customer clicks on returning Dropdown list and selects July3 again")
	public void Customer_clicks_on_returning_Dropdown_list_and_selects_July3() {
		homepage.selectReturning1();
	}

	@And("Customer clicks on search3")
	public void customer_clicks_on_search() {
		homepage.clickSearch();
	}

	@Then("Customer sees no seats available message")
	public void customer_sees_no_seats_available_message() {
		homepage.verifyNoseatavailable();
	}
}
