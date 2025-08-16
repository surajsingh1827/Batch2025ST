package pages;



import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.TestBase;
import utility.HandleDropDown;


public class Inventorypage extends TestBase
{
	//object repository
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-fleece-jacket']") private WebElement productjacket;
	@FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-backpack']") private WebElement productbackpack;
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-bolt-t-shirt']") private WebElement productTshirt;
	@FindBy(xpath="//button[@id='add-to-cart-test.allthethings()-t-shirt-(red)']") private WebElement productTshirtRed;
	@FindBy(xpath = "//button[@id='remove-test.allthethings()-t-shirt-(red)']") private WebElement removeproductTshirtRed;
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-bike-light']") private WebElement productbikelight;
	@FindBy(xpath = "//button[@id='remove-sauce-labs-bike-light']") private WebElement removeproductbikelight;
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-onesie']") private WebElement productonesie;
	@FindBy(xpath="//span[text()='Products']") private WebElement producttext;
	@FindBy(xpath="//select[@class='product_sort_container']") private WebElement dropdown;
	@FindBy(xpath="//span[@class='shopping_cart_badge']") private WebElement cartcount;
	@FindBy(xpath="//a[@class='shopping_cart_link']") private WebElement carticon;
	@FindBy(xpath = "//a[text()='Twitter']") private WebElement Twitterlogo;
	@FindBy(xpath = "//a[text()='Facebook']") private WebElement facebooklogo;
	@FindBy(xpath = "//a[text()='LinkedIn']") private WebElement linkedinlogo;
	
	public Inventorypage() 
	{
		PageFactory.initElements(driver, this);
	}
	public void Clickoncarticon() 
	{
		carticon.click();
	}
public String verifyURLofApplication() 
	{	
		return driver.getCurrentUrl();
	}
	public String verifyTitleOfApplication()
	{
		return driver.getTitle();
		}
	public boolean verifyproducttext()
	{
		return producttext.isDisplayed();
		}
	public boolean verifyTwitterlogo()
	{
		return Twitterlogo.isDisplayed();
		}
	public boolean verifyfacebooklogo() 
	{
		return facebooklogo.isDisplayed();
		}
	public boolean verifylinkedinlogo() 
	{
		return linkedinlogo.isDisplayed();
		
	}
	public String add6product() throws InterruptedException 
	{
		HandleDropDown.handleselect(dropdown, "Price (high to low)");
		Thread.sleep(5000);
		productjacket.click();
		productbackpack.click();
		productTshirt.click();
		productTshirtRed.click();
		productbikelight.click();
		productonesie.click();
		return carticon.getText();
		}
	public String removeproducts() throws InterruptedException
	{
		add6product();
		Thread.sleep(5000);
		removeproductTshirtRed.click();
		removeproductbikelight.click();
		return carticon.getText();
		
	}

}
