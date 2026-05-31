package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginWithDataSteps {
	
	// CRTL + SHIFT + O
	@Given("user should be at login page")
	public void user_should_be_at_login_page() {
	  System.out.println("Nav to Login");
	}
	@When("user enters username as {string}")
	public void user_enters_username_as(String username) {
	   System.out.println("Received username value is :"+username);
		
	}
	@When("user enters password as {string}")
	public void user_enters_password_as(String pwd) {
	   System.out.println("Received password value is : "+pwd);
	}
	@When("user clicks on login {double} button")
	public void user_clicks_on_login_button(Double value) {
	  System.out.println("Clicked on login button with value : "+value);
	}
	@Then("user should get logged into application")
	public void user_should_get_logged_into_application() {
	   System.out.println("Login validated!!!");
	}


}
