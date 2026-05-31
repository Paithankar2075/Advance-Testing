package com.att13dec.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage extends BasePage{
	
	@FindBy(xpath = "//*[@id='twotabsearchtextbox']")
	private WebElement searchTextBox;
	
	@FindBy(xpath = "//*[@id='nav-search-submit-button']")
	private WebElement searchButton;
	
	@FindBy(xpath = "//*[@role='listitem']//*[contains(text(),'Redmi A4 5G (Starry Black')]")
	private WebElement results;
	
	public SearchPage(WebDriver driver)
	{
		super(driver);
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void searchProduct(String productToBeSearched)
	{
		clearAndSendKeys(searchTextBox, productToBeSearched);
		
		click(searchButton);
		
		
		
	}
	
	public boolean isMobilePhoneDisplayed()
	{
		waitForVisibilityOfElement(results);
		
		boolean isDisplaying = results.isDisplayed();
		
		return isDisplaying;
		
	}
	
	
	

}
