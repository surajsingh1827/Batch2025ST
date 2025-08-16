package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.TestBase;

public class Completepage extends TestBase
{
	// object repository
	@FindBy (xpath = "//span[@class='title']") private WebElement CompletepageTxt;
	@FindBy(xpath = "//img[@class='pony_express']") private WebElement ponyimg;
	@FindBy(xpath = "//h2[text()='Thank you for your order!']") private WebElement HeadlineTFO;
	@FindBy(xpath = "//div[text()='Your order has been dispatched, and will arrive just as fast as the pony can get there!']") private WebElement CompleteTxt;
	@FindBy(xpath = "//button[text()='Back Home']") private WebElement BacktoHomeBtn;
	
	public Completepage() 
	{
		PageFactory.initElements(driver,this);
	}
	
	public String CompletePageTxt()
	{
		return CompletepageTxt.getText();
		}
	public boolean PonyImage()
	{
		return ponyimg.isDisplayed();
		}
	public String HeadlineofTFO() 
	{
		return HeadlineTFO.getText();
		}
	public String CompleteTxt()
	{
		return CompleteTxt.getText() ;
		
	}
	public boolean BackHomeBtn() 
	{
		BacktoHomeBtn.click();
		return BacktoHomeBtn.isDisplayed() ;
		
	}
	private By BacktoHomeBtn1 =By.id("back-to-products");
	public void clickfinish() 
	{
		driver.findElement(BacktoHomeBtn1).click();
	}
	
	
	
	

}

