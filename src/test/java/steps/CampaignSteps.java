package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CampaignSteps {
	
	@Given("user should be at campaign page")
	public void user_should_be_at_campaign_page() {
	   System.out.println("Given statement");
	}
	@When("user click on create campaign button")
	public void user_click_on_create_campaign_button() {
	   System.out.println("Clicked on campaign button");
	}
	@When("user enters information")
	public void user_enters_information() {
	  System.out.println("information entered");
	}
	@Then("campaign should get created")
	public void campaign_should_get_created() {
	   System.out.println("Campaign created!!!");
	}
	
	@When("user clicks on the send campaign")
	public void user_clicks_on_the_send_campaign() {
	   System.out.println("Clicked on send campaign");
	}
	@Then("user should see the sent count of email")
	public void user_should_see_the_sent_count_of_email() {
	   System.out.println("Sent count validated!!");
	}
	
	@When("user click on schedule campaign")
	public void user_click_on_schedule_campaign() {
	   System.out.println("clicked on scheduled campaign");
	}
	@When("user enters the schedule time")
	public void user_enters_the_schedule_time() {
	    System.out.println("Schedule time entered");
	}
	@Then("campaign should get scheduled")
	public void campaign_should_get_scheduled() {
	  System.out.println("Campaign scheduled!!!");
	}

}
