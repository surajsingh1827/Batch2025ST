package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.TestBase;

public class Cartpage extends TestBase
{
//object repository
	@FindBy(xpath = "//span[text()='Your Cart']") private WebElement cartTitle;
	@FindBy(xpath = "//div[text()='QTY']") private WebElement QTyLabel;
	@FindBy(xpath ="//div[@class='cart_desc_label']" ) private WebElement descriptionlabel;
	@FindBy(xpath = "//button[@id='checkout']") private WebElement checkoutBtn;
	
	public Cartpage() 
	{
		PageFactory.initElements(driver, this);
		}
	
	
	public String verifypagecartTitle() 
	{
		
		return cartTitle.getText();
		}
	public String verifyQTyLabel()
	{
		return QTyLabel.getText();
		}
	public String verifydescriptionLabel()
	{
		return descriptionlabel.getText();
		
		}
	
	private By checkoutBtn1=By.id("checkout");
	public void clickcheckout() 
	{
		driver.findElement(checkoutBtn1).click();
	}
	
	
	
	
	
	
	
}
