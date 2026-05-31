package com.att13dec.pages;

import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage{
	private	WebDriver driver;
	
	@FindBy(xpath = "//a[@id='nav-cart']")
	private WebElement cartIcon;
	
	@FindBy(xpath = "//*[@alt='WA']/parent::a")
	private WebElement dealsSection;
	
	@FindBy(xpath = "//span[text()='Women']")
	private WebElement chargerText;
	
	public HomePage(WebDriver driver)
	{
		super(driver);
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public String getTitleOfPage()
	{
		String title = driver.getTitle();
		
		return title;
	}
	
	public boolean isCartIconDisplayed()
	{
		boolean isDisplaying = cartIcon.isDisplayed();
		
		return isDisplaying;
	}
	
	
	public void checkoutDealsSection()
	{
		WebElement element = waitForVisibilityOfElement(dealsSection);
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].click();", element);
		
	}
	
	public boolean validateTextOnDealsPage()
	{
		String parentWindowId = driver.getWindowHandle();
		
		Set<String> allWindowId = driver.getWindowHandles();
		
		for(String winId :allWindowId)
		{
			if(!(winId.equals(parentWindowId)))
			{
				driver.switchTo().window(winId);
				break;
			}
		}
		WebElement element = waitForVisibilityOfElement(chargerText);
		
		boolean isDisplaying = element.isDisplayed();
		
		return isDisplaying;
	}
	
	
	
	public void abc()
	{
		
	}
	
}
