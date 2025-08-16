package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.TestBase;

public class checkoutstep2page extends TestBase
{
	// object repository
	
	@FindBy(xpath = "//span[text()='Checkout: Overview']") private WebElement CheckoutOverview;
	@FindBy(xpath = "//div[text()='Payment Information:']") private WebElement PIText;
	@FindBy(xpath = "//div[text()='SauceCard #31337']") private WebElement SauceCard;
	@FindBy(xpath = "//div[text()='Shipping Information:']") private WebElement SItext;
	@FindBy(xpath = "//div[text()='Free Pony Express Delivery!']") private WebElement EDText;
	@FindBy(xpath = "//div[text()='Price Total']") private WebElement PriceTText;
	@FindBy(xpath = "//div[text()='Item total: $']") private WebElement Itemtotal;
	@FindBy(xpath = "//div[@class='summary_tax_label']") private WebElement Taxlabel;
	@FindBy(xpath = "//div[@class='summary_total_label']") private WebElement Totallabel;
	@FindBy(xpath = "//button[@id='finish']") private WebElement finishbutton;
	
	public checkoutstep2page()
	{
		PageFactory.initElements(driver, this);
	}
	
	public String CheckoutOverviewPage() 
	{
		return CheckoutOverview.getText();
		
	}
	public String PaymentInformation() 
	{
		return PIText.getText();
		}
	public String SauceCardLabel() 
	{
		return SauceCard.getText() ;
		}
	public String ShippingInformation()
	{
		return SItext.getText() ;
		}
	public String ExpressDelivery()
	{
		return EDText.getText();
		}
	public String priceTotal()
	{
		return PriceTText.getText() ;
		}
	public String Subtotallabel() 
	{
		return Itemtotal.getText();
		}
	public String Taxlabel()
	{
		return Taxlabel.getText();
		}
	public String TotalLabel()
	{
		return Totallabel.getText() ;
		}
	private By finishbuttonl=By.id("finish");
	public void clickfinish() 
	{
		driver.findElement(finishbuttonl).click();
	}
	
}

