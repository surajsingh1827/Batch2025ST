package utility;

import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

import base.TestBase;
import java.text.SimpleDateFormat;

public class Extent_Reports extends TestBase
{
	static ExtentReports report;
	public static ExtentReports getReportInstance()
	{
		if (report==null)
		{
		String	Reportname= new SimpleDateFormat("dd-MM-YYYY ss-mm-HH").format(new Date());
		ExtentHtmlReporter htmlreporter=new ExtentHtmlReporter("C:\\Users\\suraj singh\\eclipse-workspace\\May2025BatchMavenProject\\Extent_ReportsFolder\\"+Reportname+".html");
		report=new ExtentReports();
		report.attachReporter(htmlreporter);
		report.setSystemInfo("Os","Windows");
		report.setSystemInfo("Environment","SIT");
		report.setSystemInfo("Build","102.02.02.08");
		report.setSystemInfo("Browser","Chrome");
	     htmlreporter.config().setDocumentTitle("UI Testing Documents");
	     htmlreporter.config().setReportName("UI Test Report");
			
		}
		return report;
	}

}
