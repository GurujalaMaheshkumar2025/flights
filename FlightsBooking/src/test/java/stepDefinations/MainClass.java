package stepDefinations;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.FlightsPage;
import pages.HomePage;
import requirements.DriverFactory;

public class MainClass {
	WebDriver driver;
	HomePage hp;
	DriverFactory df;
	FlightsPage ft;

//Waits wt =new Waits(driver);
	@Given("User launches the Cleartrip website")
	public void user_launches_the_cleartrip_website() throws Exception {
//	   df=new DriverFactory();
//	   driver=df.openBrowser();
		driver = Hooks.driver;
		String title = driver.getTitle();

		if (title.contains("Cleartrip")) {
			Hooks.test.pass("Website launched successfully");
		} else {
			Hooks.test.fail("Website launch failed");
			throw new AssertionError("Launch failed");
		}
	}

	@When("User dismisses any sign-in popup if displayed")
	public void user_dismisses_any_sign_in_popup_if_displayed() throws Exception {
//	    hp=new HomePage(driver);
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//	    hp.waitForLoader();
//	    hp.clickBtn();
		hp = new HomePage(driver);

		try {
			hp.waitForLoader();
			hp.clickBtn();

			Hooks.test.pass("Popup handled successfully");
		} catch (Exception e) {
			Hooks.test.info("Popup not present");
		}
	}

	@When("User selects Flights option")
	public void user_selects_flights_option() {
		ft = new FlightsPage(driver);
//	   ft.clickwherefrom("Mumbai, IN - Chatrapati Shivaji Airport (BOM)");
//	   ft.clickwhereto("DEL - New Delhi, IN");
//	   ft.clicksearchFlight();

//	   ft.clickwherefrom("Mumbai, IN - Chatrapati Shivaji Airport (BOM)");
//	   Hooks.test.pass("From city selected: Mumbai");
//	    ft.clickwhereto("New Delhi, IN - Indira Gandhi Airport (DEL)");
//	    Hooks.test.pass("To city selected: Delhi");
//	    ft.clicksearchFlight();
//	    Hooks.test.pass("Clicked on Search Flights button");
//	   ft.selectJourneyDates("7", "12");
	}

	@When("User chooses One Way journey")
	public void user_chooses_one_way_journey() {
		System.out.print("oneWay");
	}

	@When("User enters From city using suggestion list")
	public void user_enters_from_city_using_suggestion_list() {
		ft.clickwherefrom("Mumbai, IN - Chatrapati Shivaji Airport (BOM)");
		Hooks.test.pass("From city selected: Mumbai");
	}

	@When("User enters To city using suggestion list")
	public void user_enters_to_city_using_suggestion_list() {
		ft.clickwhereto("New Delhi, IN - Indira Gandhi Airport (DEL)");
		Hooks.test.pass("To city selected: Delhi");
	}

	@When("User selects a future departure date")
	public void user_selects_a_future_departure_date() {
		System.out.print("date");
	}

	@When("User clicks on Search flights button")
	public void user_clicks_on_search_flights_button() {
		ft.clicksearchFlight();
		Hooks.test.pass("Clicked on Search Flights button");
	}

	@Then("User should see flight results displayed")
	public void user_should_see_flight_results_displayed() {
          
	}

	@Then("Each result should show airline name and price")
	public void each_result_should_show_airline_name_and_price() {

	}

}
