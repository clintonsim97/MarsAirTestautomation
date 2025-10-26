package StepDefinitions;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pagefactory.HomePage_PF;

public class MarsAirLogoLink {
	
	WebDriver driver = Hooks.driver; // driver instance from Hooks
	HomePage_PF homepage;
	
	// Define Steps : Customer does a successful search and clicks on Mars Air logo to route back to home page
	
	@Given("Customer launch Mars Airlines UI page on chrome1")
	public void customer_launch_mars_airlines_ui_page_on_chrome() {
		driver.get("https://marsair.recruiting.thoughtworks.net/ClintonSim");
		homepage = new HomePage_PF(driver);	

	}

	
	@And ("Customer makes a successful search for flights")
	public void customer_makes_a_successful_search_for_flights() {
		homepage.selectDeparting();
		homepage.selectReturning();
		homepage.clickSearch();

	}
	
	@And ("Customer clicks on Mars Air Logo")
	public void customer_clicks_on_Mars_Air_logo() {
		homepage.clickMarsairlogo();

	}
	
	@Then ("Customer routes back to home page and sees Welcome to MarsAir!")
	public void Customer_routes_back_to_home_page_and_sees_Welcome_to_MarsAir () {
		homepage.verifyWelcometomarsairtext();	
		
	}

}
