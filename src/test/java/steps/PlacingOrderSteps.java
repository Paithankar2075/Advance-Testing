package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PlacingOrderSteps {
	
	 String productId;
	static String timeValue;
	
	@Given("I should be at the product page")
	public void i_should_be_at_the_product_page() {
	   System.out.println("Given statement");
	}
	@When("I click on add to cart button")
	public void i_click_on_add_to_cart_button() {
	   System.out.println("Clicked on add to cart");
	    productId = "adu32984bwedb923dbwe";
	    
	    System.out.println("Created product id is :"+productId);
	    
	     timeValue = "01-Jan-2026:07:37:42";
	}
	@Then("Product should get added to cart")
	public void product_should_get_added_to_cart() {
	   System.out.println("Product addition validated!!!");
	}
	
	public String getProductId()
	{
		return productId;
	}
	
	@Given("product is already added to cart")
	public void product_is_already_added_to_cart() {
	  System.out.println("Given for 2nd scenario");
	}
	@When("I place the order")
	public void i_place_the_order() {
	   System.out.println("ordering placing....");
	}
	@Then("Order confirmation message should display")
	public void order_confirmation_message_should_display() {
	    System.out.println("Confirmation message validated with id :"+productId);
	
	System.out.println("Captured time value is :"+timeValue);
	}
	


}
