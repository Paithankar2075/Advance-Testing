package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import io.cucumber.datatable.DataTable;

public class RegistrationSteps {

	@Given("user is at accounts page")
	public void user_is_at_accounts_page() {
		System.out.println("Given statement");
	}

	@When("user enters the following data")
	public void user_enters_the_following_data(DataTable dataTable) {

		List<List<String>> data = dataTable.asLists();

		List<String> firstList = data.get(0);

		System.out.println(firstList);

		String emailAddress = firstList.get(2);

		System.out.println("Email address is : " + emailAddress);

		String phoneNumber = data.get(1).get(3);

		System.out.println("Phone number is : " + phoneNumber);

		System.out.println("Printing all values from 0th list");

		for (String value : firstList) {
			System.out.println(value);
		}

		long phoneInLong = Long.parseLong(phoneNumber);

		System.out.println(phoneInLong);
		
		System.out.println("****************************************");
		
		List<Map<String, String>> mapData = dataTable.asMaps();
		
		Map<String, String> list1 = mapData.get(0);
		
		System.out.println(list1);
		
		String emailValueOf0th = list1.get("email");
		
		System.out.println(emailValueOf0th);
		

	}

	@When("user clicks on submit button")
	public void user_clicks_on_submit_button() {
		System.out.println("clicked on submit");
	}

	@Then("user should get confirmation")
	public void user_should_get_confirmation() {
		System.out.println("Application submitted");
	}

}
