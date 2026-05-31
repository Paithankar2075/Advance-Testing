package com.att13dec.uiappfeatures;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.att13dec.drivermanager.DriverFactory;
import com.att13dec.drivermanager.PageFactoryManager;
import com.att13dec.pages.HomePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.ReadProperty;

public class HomePageSteps {
	HomePage homePageObject;
	public HomePageSteps()
	{
		homePageObject = new PageFactoryManager().getHomePageObject(DriverFactory.getDriver());
	
	}
	
	@Given("user is at landing page")
	public void user_is_at_landing_page() throws InterruptedException, IOException {
	  WebDriver driver = DriverFactory.getDriver();
	  
	  driver.get(ReadProperty.getPropData("testsiteurl"));
	  
	  Thread.sleep(2000);
	  
	  driver.navigate().refresh();
	  
	}
	  

	@Then("cart icon should get displayed")
	public void cart_icon_should_get_displayed() {
	   
		boolean isDisplayed = homePageObject.isCartIconDisplayed();
		
		Assert.assertEquals(isDisplayed, true);
		
	}

	
	@When("user click on deals")
	public void user_click_on_deals() {
	   homePageObject.checkoutDealsSection();
	}
	@Then("user should redirect to deal page")
	public void user_should_redirect_to_deal_page() {
		boolean isDisplayed = homePageObject.validateTextOnDealsPage();
		
		Assert.assertEquals(isDisplayed, true);
	}
	@Then("page title should contains {string}")
	public void page_title_should_contains(String string) {
	 String title = homePageObject.getTitleOfPage();
	 
	 boolean isPresent = title.contains(string);
	 
	 Assert.assertEquals(isPresent, true);
	 
	 
	}

	
	

}
