package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {


	@Given("I am at the login page")
	public void navigateToLogin()
	{
		System.out.println("Navigated to login");
	}

	@When("I enter username")
	public void enteringUsrname()
	{
		System.out.println("entered username");
	}
	
	@When("I enter password")
	public void enteringPwd()
	{
		System.out.println("Password entered");
	}
	
	@When("I click on login button")
	public void submit()
	{
		System.out.println("Clicked on login");
	}
	
	@Then("I should be able to login")
	public void validateLogin()
	{
		System.out.println("Login Validated!!!");
		
	}
	
	@Then("page title should display")
	public void validateTitle()
	{
		System.out.println("title validated!!!");
	}
	
	
}
