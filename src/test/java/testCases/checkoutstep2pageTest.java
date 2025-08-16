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
import pages.checkoutstep2page;
import utility.Screenshot;

public class checkoutstep2pageTest extends TestBase
{
	LoginPage login;
	Inventorypage invent;
	Cartpage cart;
	checkoutPage check;
	checkoutstep2page check2;

@BeforeMethod
public void setUp() throws IOException, InterruptedException
{
	initialization();
	login=new LoginPage();
	invent=new Inventorypage();
	cart=new Cartpage();
	check=new checkoutPage();
	check2=new checkoutstep2page();
	login.loginToApplication();
	invent.add6product();
	invent.Clickoncarticon();
	cart.clickcheckout();
	check.checkoutPage();
	}
@Test
public void CheckoutOverviewPageTest()
{
	String expText="Checkout: Overview";
	String actText=check2.CheckoutOverviewPage();
	Assert.assertEquals(expText,actText);
	Reporter.log("The Text = "+actText);
}
@Test
public void PaymentInformationTest() 
{
	String expText="Payment Information:";
	String actText=check2.PaymentInformation();
	Assert.assertEquals(expText,actText);
	}
@Test
public void SauceCardLabelTest()
{
	String expLabel="SauceCard #31337";
	String actLabel=check2.SauceCardLabel();
	Assert.assertEquals(expLabel,actLabel);
	Reporter.log("The Sauce Label = "+actLabel);
}
@Test
public void ShippingInformationTest()
{ String expSI="Shipping Information:";
String actSI=check2.ShippingInformation();
Assert.assertEquals(expSI,actSI);
Reporter.log("Shipping Information = "+actSI);
	}
@Test
public void ExpressDeliveryTest() 
{
	String expED="Free Pony Express Delivery!";
	String actED=check2.ExpressDelivery();
	Assert.assertEquals(expED,actED);
	Reporter.log("Express Delevery = "+actED);
}
@Test
public void priceTotalTest() 
{
	String expPT="Price Total";
	String actPT=check2.priceTotal();
	Assert.assertEquals(expPT,actPT);
	Reporter.log("Price Total = "+actPT);
}
@Test
public void SubtotallabelTest() 
{
	String expSubTotal="Item total: $129.94";
	String actSubTotal=check2.Subtotallabel();
	Assert.assertEquals(expSubTotal,actSubTotal);
	Reporter.log("SubTotal Label =" +actSubTotal);
}
@Test
public void TaxlabelTest() 
{
	String expLabel="Tax: $10.40";
	String actLabel=check2.Taxlabel();
	Assert.assertEquals(expLabel,actLabel);
	Reporter.log("Tax Label = "+actLabel);
	}
@Test
public void TotalLabelTest() 
{
	String expTotal="Total: $140.34";
	String actTotal=check2.TotalLabel();
	Assert.assertEquals(expTotal,actTotal);
	Reporter.log("Total Label = "+actTotal);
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
