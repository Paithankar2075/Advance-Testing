package com.att13dec.uiappfeatures;

import org.testng.Assert;

import com.att13dec.drivermanager.DriverFactory;
import com.att13dec.drivermanager.PageFactoryManager;
import com.att13dec.pages.SearchPage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchSteps {
	SearchPage searchPageObject;
	
	public SearchSteps()
	{
		searchPageObject = new PageFactoryManager().getSearchPageObject(DriverFactory.getDriver());
	}
	
	@When("user search the {string} in text field")
	public void user_search_the_in_text_field(String string) {
		searchPageObject.searchProduct(string);
	}
	@Then("mobile search results should displayed")
	public void mobile_search_results_should_displayed() {
		boolean isDisplaying = searchPageObject.isMobilePhoneDisplayed();
		
		Assert.assertEquals(isDisplaying, true);
	}

}
