package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;

import base.TestBase;
import java.io.IOException;
import utility.ReadData;

public class LoginPage extends TestBase
{
	//object repository
	@FindBy(xpath = "//input[@id='user-name']")private WebElement userNameTxtBox;
	@FindBy(xpath="//input[@id='password']") private WebElement passwordTxtBox;
	@FindBy(xpath="//input[@id='login-button']")private WebElement loginBtn;
	public LoginPage() 
	{
		PageFactory.initElements(driver, this);
	}
	public String loginToApplication() throws IOException 
	{
		logger=report.createTest("Login to Sauce Lab Application ");
		userNameTxtBox.sendKeys(ReadData.readPropertyFile("Username"));
		logger.log(Status.INFO,"Username is Entered");
		passwordTxtBox.sendKeys(ReadData.readPropertyFile("Password"));
		logger.log(Status.INFO,"Password is Entered");
		loginBtn.click();
		logger.log(Status.INFO,"Login Button Clicked");
		logger.log(Status.PASS,"Login Successfully");
		return driver.getCurrentUrl();
		
		}
	public String loginToApplicationWithMultiCred(String UserName, String password)
	{
	userNameTxtBox.sendKeys(UserName);
	passwordTxtBox.sendKeys(password);
	loginBtn.click();
		return driver.getCurrentUrl() ;
	
	}
	public String verifyURLofApplication() 
{
	return driver.getCurrentUrl();//https://www.saucedemo.com/	
}
public String verifyTitleOfApplication()
{
	return driver.getTitle();
	
}

}

