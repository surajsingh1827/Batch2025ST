package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.TestBase;

public class checkoutPage extends TestBase
{
	//object repository
	@FindBy(xpath = "//input[@id='first-name']") private WebElement firstnameTxtbox;
	@FindBy(xpath = "//input[@id='last-name']") private WebElement lastnameTxtbox;
	@FindBy(xpath = "//input[@id='postal-code']") private WebElement zipcodeTxtbox;
	@FindBy(xpath = "//input[@id='continue']") private WebElement continueBtn;
	@FindBy(xpath = "//span[@class='title']") private WebElement CheckoutpageTitle;
	
	public checkoutPage()
	{
		PageFactory.initElements(driver,this);
	}
	public String checkoutPage() 
	{
		firstnameTxtbox.sendKeys("Suraj singh");
		lastnameTxtbox.sendKeys("Singh@1827");
		zipcodeTxtbox.sendKeys("209402");
		continueBtn.click();
		return driver.getCurrentUrl();
	}
	public boolean CheckoutOverviewtext()
	{
		return CheckoutpageTitle.isDisplayed();
		
		
	}

}
