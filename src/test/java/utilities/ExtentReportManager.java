package utilities;


import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.IReporter;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestNGListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener{

	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	
	String repName;
	public void onStart(ITestContext testContext)
	{
		/*SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		Date dt=new Date();
		String currentdatetimestamp=df.format(dt); // converts date to String in timestamp format
	*/
		
	String timestamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	
	repName="Test-Report-"+ timestamp +".html";
	sparkReporter=new ExtentSparkReporter(".\\reports\\" + repName); // specify location of reports
	sparkReporter.config().setDocumentTitle("MichaelPage Automation Report");// Title of report
	sparkReporter.config().setReportName("MichaelPage Functional Testing");//name of the report
	sparkReporter.config().setTheme(Theme.DARK);
	
	extent=new ExtentReports();
	extent.attachReporter(sparkReporter);
	extent.setSystemInfo("Application", "MichaelPage");
	extent.setSystemInfo("Module", "User"); // Admin - Name of app module
	extent.setSystemInfo("Sub Module", "LoginUser");// name of app submodule
	extent.setSystemInfo("Username",System.getProperty("user.name")); // returns current system user 
	extent.setSystemInfo("Environment", "QA");
	
	String os=testContext.getCurrentXmlTest().getParameter("os");
	extent.setSystemInfo("Operating System", os);
	
	//dynamically capturing parameters from xml file using testContext methods
	String browser=testContext.getCurrentXmlTest().getParameter("browser");
	extent.setSystemInfo("Browser", browser);
	
	List<String> includedGroups=testContext.getCurrentXmlTest().getIncludedGroups();
	
	if(!includedGroups.isEmpty()) // if included groups available in XML suite
	{
		extent.setSystemInfo("Groups", includedGroups.toString());
		// adds all the group names to report (to display all list collection element a.toString())
			
	}
	}
	
	public void onTestSuccess(ITestResult result)
	{
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());//to display groups in report
		test.log(Status.PASS,result.getName()+"got successfully executed");
		
	}
	
	public void onTestFailure(ITestResult result)
	{
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());//to display groups in report
		
		test.log(Status.FAIL,result.getName()+"got failed");
		test.log(Status.INFO, result.getThrowable().getMessage());
		
		//capturing and attaching screenshot of the failure
		
		try
		{
			String imgPath=new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		}
		catch(IOException e1)
		{
			e1.printStackTrace(); // prints warning message in console window
		}
		
	}
	
	public void onTestSkipped(ITestResult result)
	{
		test=extent.createTest(result.getClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		
		test.log(Status.SKIP,result.getName()+"got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());
		
		
	}
	
	public void onFinished(ITestContext testContext)
	{
		extent.flush(); // consolidate all information from report and generates report
		
		//To open report automatically from Projects location->reports folder
		String pathOfExtentReport=System.getProperty("user.dir")+"\\reports"+repName;
		File extentReport =new File(pathOfExtentReport);
		
		try
		{
			Desktop.getDesktop().browse(extentReport.toURI());//open report on browser .html report
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	// To send automation report to the team

/*	  try
	 {
		  URL url = new URL("file:///"+System.getProperty("user.dir")+"\\reports\\"+repName);
		  
		  //create email message 
		  
		  ImageHtmlEmail email =new ImageHtmlEmail();
		  email.setDataSourceResolver(new DataSourceUrlResolver(url));
		  email.setHostName("smtp.googlemail.com"); // works only for gmail
		  email.setSmtpPort(465);
		  email.setAuthenticator(new DefaultAuthenticator("priyaviswanath369@gmail.com","password"));
		  email.setSSLOnConnect(true);
		  email.setFrom("priyaviswanath369@gmail.com");//sender
		  email.setSubject("Test Results");
		  email.setMsg("Please find Attached Report..");
		  email.addTo("vijay.gantedi@gmail.com");//receiver email // DL email provided by company 
		  email.attach(url, "extent report", "please check report..");
		  email.send();// send the email
	 }
	  catch(Exception e)
	  {
		  e.printStackTrace();
		    
	 }
	 */ 
  
}
