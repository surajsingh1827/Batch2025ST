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
import pages.Completepage;
import pages.Inventorypage;
import pages.LoginPage;
import pages.checkoutPage;
import pages.checkoutstep2page;
import utility.Screenshot;

public class CompletepageTest extends TestBase
{
	LoginPage login;
	Inventorypage invent;
	Cartpage cart;
	checkoutPage check;
	checkoutstep2page check2;
	Completepage com;
	
	@BeforeMethod
	public void setUp() throws IOException, InterruptedException
	{
		initialization();
		login=new LoginPage();
		invent=new Inventorypage();
		cart=new Cartpage();
		check=new checkoutPage();
		check2=new checkoutstep2page();
		com=new Completepage();
		login.loginToApplication();
		invent.add6product();
		invent.Clickoncarticon();
		cart.clickcheckout();
		check.checkoutPage();
		check2.CheckoutOverviewPage();
		check2.clickfinish();
		
		}
	@Test
	public void CompletePageTxtTest()
	{
		String expTitle="Checkout: Complete!";
		String actTitle=com.CompletePageTxt();
		Assert.assertEquals(expTitle,actTitle);
		Reporter.log("Page Title = "+actTitle);
	}
	@Test
	public void PonyImageTest() 
	{
	boolean result = com.PonyImage();
	Assert.assertEquals(result,true);
	Reporter.log("Pony Img = "+result);
	}
	@Test
	public void HeadlineofTFOTest() 
	{
		String expHeadline="Thank you for your order!";
		String actHeadline=com.HeadlineofTFO();
		Assert.assertEquals(expHeadline,actHeadline);
		Reporter.log(" The Headline = "+actHeadline);
				}
	@Test
	public void CompleteTxtTest()
	{
		String expTxt="Your order has been dispatched, and will arrive just as fast as the pony can get there!";
		String actTxt=com.CompleteTxt();
		Assert.assertEquals(expTxt,actTxt);
		Reporter.log("Complete Text = "+actTxt);
	}
	@Test
	public void BackHomeBtnTest() 
	{
		boolean result = com.BackHomeBtn();
		Assert.assertEquals(result,true);
		Reporter.log("Back Home Button = "+result);
		
	}
	
	@AfterMethod
	public void closeBrowser(ITestResult it) throws IOException, InterruptedException 
	{
			if(it.FAILURE==it.getStatus()) 
			{
				Screenshot.sc(it.getName());
				
			}
			Thread.sleep(5000);
		driver.close();
	}

	
}
