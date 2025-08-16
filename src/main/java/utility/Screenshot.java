package utility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import base.TestBase;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;

public class Screenshot extends TestBase
{
	public static String getdate()
	{
		return new SimpleDateFormat("dd-MM-YYYY ss-mm-HH").format(new Date());
		}
	public static void sc(String nameofMethod) throws IOException
	{
		File sourse = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\suraj singh\\eclipse-workspace\\May2025BatchMavenProject\\Screenshot_Folder\\"+nameofMethod+"--"+getdate()+".jpeg");
		FileHandler.copy(sourse, dest);
	}

}
