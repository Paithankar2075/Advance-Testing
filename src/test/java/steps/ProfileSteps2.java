package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProfileSteps2 {
	// Ctrl +Shift + O
	@Given("I have logged into the app")
	public void i_have_logged_into_the_app() {
		System.out.println("Logged into the app");
	}

	@Given("I am at home page")
	public void i_am_at_home_page() {
		System.out.println("Nav to home page");
	}

	@When("I click on add profile button")
	public void i_click_on_add_profile_button() {
		System.out.println("Clicked on add profile button");
	}

	@When("I enter the data")
	public void i_enter_the_data() {
		System.out.println("Adding data");
	}

	@Then("Profile should get added")
	public void profile_should_get_added() {
		System.out.println("Profile added!!!");
	}

	@When("I click on edit profile button")
	public void i_click_on_edit_profile_button() {
		System.out.println("Clicked on edit button");
		throw new NullPointerException("deliberately throwing the exception");
	}

	@When("I modify the data")
	public void i_modify_the_data() {
	System.out.println("data modified");
	}

	@Then("Profile should get updated")
	public void profile_should_get_updated() {
		System.out.println("Profile updated!!");
	}

	@When("I click on delete profile button")
	public void i_click_on_delete_profile_button() {
		System.out.println("clicked on delete button");
	}

	@Then("Profile should get deleted")
	public void profile_should_get_deleted() {
		System.out.println("Profile deleted");
	}

}
