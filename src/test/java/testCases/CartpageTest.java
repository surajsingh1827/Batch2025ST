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
import utility.Screenshot;

public class CartpageTest extends TestBase
{
	LoginPage login;
	Inventorypage invent;
	Cartpage cart;
	
	@BeforeMethod
	public void setUp() throws IOException, InterruptedException
	{
		initialization();
		login=new LoginPage();
		invent=new Inventorypage();
		cart=new Cartpage();
		login.loginToApplication();
		invent.add6product();
		invent.Clickoncarticon();
		
	}
	
	
	@Test
	public void verifydescriptionLabelTest() 
	{
		String expDescriptionLabel="Description";
		String actDescrriptionLabel=cart.verifydescriptionLabel();
		Assert.assertEquals(expDescriptionLabel,actDescrriptionLabel);
		Reporter.log("The description Label = "+actDescrriptionLabel);
		
	}
	@Test
	public void verifypagecartTitleTest() 
	{
		String expcartTitle="Your Cart";
		String actcartTitle=cart.verifypagecartTitle();
		Assert.assertEquals(expcartTitle,actcartTitle);
		Reporter.log("The Cart title of cartpage = "+actcartTitle);
	}
	@Test
	public void verifyQTyLabelTest() 
	{ 
		String expQTYLabel="QTY";
		String actQTYLabel=cart.verifyQTyLabel();
		Assert.assertEquals(expQTYLabel,actQTYLabel );
		Reporter.log("The QTY Label = "+actQTYLabel);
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
