package testCases;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.TestBase;
import java.io.IOException;
import pages.Inventorypage;
import pages.LoginPage;
import utility.Screenshot;

public class InventorypageTest extends TestBase
{
	LoginPage login;
	Inventorypage invent;
	
	@BeforeMethod
	public void setUp() throws IOException
	{
		initialization();
		login=new LoginPage();
		invent=new Inventorypage();
		login.loginToApplication();
		
		}
	@Test
	public void add6productTest() throws InterruptedException 
	{
		String expCount="6";
		String actCount=invent.add6product();
		Assert.assertEquals(expCount,actCount);
		Reporter.log("The Total count of product added in cart = "+actCount);
	}
	@Test
	public void removeproductsTest() throws InterruptedException 
	{
		String expcount="4";
		String actcount=invent.removeproducts();
		Assert.assertEquals(expcount,actcount);
		Reporter.log("The total count of products after removed = "+actcount);
		
	}
		
	@Test
	public void verifyproducttextTest()
	{
		boolean result1 = invent.verifyproducttext();
		Assert.assertEquals(result1,true);
		Reporter.log("Product text = "+result1);
	}
	@Test
	public void verifyTwitterlogotest()
	{
		boolean result2 = invent.verifyTwitterlogo();
		Assert.assertEquals(result2, true);
		Reporter.log("Twitter logo = "+result2);
		}
	@Test
	public void verifyfacebooklogoTest()
	{
		boolean result3 = invent.verifyfacebooklogo();
		Assert.assertEquals(result3, true);
		Reporter.log("Facebook logo = "+result3);
	}
	@Test
	public void verifylinkedinlogoTest()
	{
		boolean result4 = invent.verifylinkedinlogo();
		Assert.assertEquals(result4,true);
		Reporter.log("LinkedIn logo = "+result4);
	}
	
	
	@Test
	public void verifyURLofApplicationTest()
	{
		String expURL="https://www.saucedemo.com/inventory.html";
		String actURL=invent.verifyURLofApplication();
		Assert.assertEquals(expURL, actURL);
		Reporter.log("The current URL of login Page = "+actURL);
		}
	@Test
	public void verifyTitleOfApplicationTest()
	{
		String expTitle="Swag Labs";
		String actTitle=invent.verifyTitleOfApplication();
		Assert.assertEquals(expTitle,actTitle);
		Reporter.log("The Title of login page = "+actTitle);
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
