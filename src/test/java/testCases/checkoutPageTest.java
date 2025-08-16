package testCases;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.TestBase;
import java.io.IOException;
import pages.Cartpage;
import pages.Inventorypage;
import pages.LoginPage;
import pages.checkoutPage;
import utility.Screenshot;

public class checkoutPageTest extends TestBase 
{
	LoginPage login;
	Inventorypage invent;
	Cartpage cart;
	checkoutPage check;
	
	@BeforeMethod
	public void setUp() throws IOException, InterruptedException
	{
		initialization();
		login=new LoginPage();
		invent=new Inventorypage();
		cart=new Cartpage();
		check=new checkoutPage();
		login.loginToApplication();
		invent.add6product();
		invent.Clickoncarticon();
		cart.clickcheckout();
	}
	
	@Test
	public void checkouttheproductsTest() 
	{
		String expprod="https://www.saucedemo.com/checkout-step-two.html";
		String actprod= check.checkoutPage();
		Assert.assertEquals(expprod,actprod);
		Reporter.log("Checkout page = "+actprod);
		}
	@Test
	public void CheckoutOverviewtextTest()
	{
		boolean result = check.CheckoutOverviewtext();
		Assert.assertEquals(result, true);
		Reporter.log("page Title = "+result);
		
		
	}
	
	@AfterMethod
	  public void closeBrowser(ITestResult it) throws IOException 
	{
			if(it.FAILURE==it.getStatus()) 
			{
				Screenshot.sc(it.getName());
				
			}
		driver.close();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
