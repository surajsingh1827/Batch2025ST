package testCases;




import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.TestBase;
import java.io.IOException;
import pages.LoginPage;
import utility.ReadData;
import utility.Screenshot;

public class LoginPageTest extends TestBase
{
LoginPage login;
@BeforeMethod
public void setUp() throws IOException
{
	initialization();
	login=new LoginPage();
}
@Test
public void verifyURLofApplicationTest() throws EncryptedDocumentException, IOException
{
	String expURL=ReadData.readExcel(0, 0);//"https://www.saucedemo.com/";
	String actURL=login.verifyURLofApplication();
	Assert.assertEquals(expURL,actURL);
	Reporter.log("The current URL of login Page = "+actURL);
}
@Test
public void verifyTitleOfApplicationTest() throws EncryptedDocumentException, IOException 
{
	String expTitle=ReadData.readExcel(0, 1);//"Swag Labs";
	String actTitle=login.verifyTitleOfApplication();
	Assert.assertEquals(expTitle,actTitle);
	Reporter.log("The Title of login page = "+actTitle);
}
@Test
public void loginToApplicationTest() throws IOException
{
	String expURL=ReadData.readExcel(0, 2);//"https://www.saucedemo.com/inventory.html";
	String actURL=login.loginToApplication();
	Assert.assertEquals(expURL,actURL);
	Reporter.log("After Successful login The URL = "+actURL);
}
@DataProvider(name="credsforlogin")
public Object[][]getData()
{
	return new Object[][]
			{
			{"standard_user","secret_sauce"},
			{"locked_out_user","secret_sauce"},
			{"problem_user","secret_sauce"},
			{"performance_glitch_user","secret_sauce"},
			{"error_user\r\n","secret_sauce"},
			{"visual_user","secret_sauce"},
			};
			}
@Test(dataProvider = "credsforlogin")
public void loginToApplicationWithMultiCredTest(String UserName, String password) 
{
	SoftAssert sa=new SoftAssert();
	String expURL="https://www.saucedemo.com/inventory.html";
	 String actURL1=login.loginToApplicationWithMultiCred(UserName,password);
	sa.assertEquals(UserName,password);
	
}

@AfterMethod
  public void closeBrowser(ITestResult it) throws IOException 
{
	if(it.FAILURE==it.getStatus())
	{
		Screenshot.sc(it.getName());
		}
	report.flush();
	
	driver.close();
}
}
