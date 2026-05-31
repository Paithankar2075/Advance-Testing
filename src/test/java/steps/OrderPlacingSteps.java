package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrderPlacingSteps {
	
	PlacingOrderSteps pos;

	public OrderPlacingSteps(PlacingOrderSteps pos)
	{
		this.pos = pos;
	}
	
	@When("I click on place order")
	public void i_click_on_place_order() {
	   System.out.println("Clicked to place order");
	  
	   System.out.println("Product id "+pos.getProductId());
	   
	   
	}
	@Then("Order should get placed")
	public void order_should_get_placed() {
	    System.out.println("Order validated!!");
	}

}
