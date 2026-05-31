package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrderSteps {

	
	@Given("user is at orders page")
	public void user_is_at_orders_page() {
	   System.out.println("Nav to orders page");
	}
	
	@When("user click on order button")
	public void user_click_on_order_button() {
	   System.out.println("Clicked on order button");
	}
	
	@When("user click on current order")
	public void user_click_on_current_order() {
	   System.out.println("Clicked on CURRENT order"); 
	}
	
	@Then("user should see current order details")
	public void user_should_see_current_order_details() {
	   System.out.println("Current order details displayed");
	}
	
	@When("user click on order history")
	public void user_click_on_order_history() {
		 System.out.println("Clicked on order HISTORY"); 
	}
	
	@Then("user should see previously order details")
	public void user_should_see_previously_order_details() {
		System.out.println("Previous order details displayed");
	}
	
	@When("user click on cancelled order")
	public void user_click_on_cancelled_order() {
		 System.out.println("Clicked on CANCELLED order"); 
	}
	
	@Then("user should see cancelled order details")
	public void user_should_see_cancelled_order_details() {
		System.out.println("CANCELLED order details displayed");
	}
}
