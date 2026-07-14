package Utilities;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import TestBase.BaseTest;

public class  extentReportManger implements ITestListener {
	
	public ExtentSparkReporter sparkReporter; // UI of the report
	public ExtentReports extent;// populate(fill) the common info on the report 
	public ExtentTest test;//Creating test case entries in the report and update status of the test method 


	String repName;

	public void onStart(ITestContext testContext)
	{
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());

		repName = "Test-Report-" + timeStamp + ".html";

		sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);//location of report

		sparkReporter.config().setDocumentTitle("Opencart Automation Report"); //Title of report
		sparkReporter.config().setReportName("Opencart Functional Testing"); // name of the report
		sparkReporter.config().setTheme(Theme.DARK); // theme of report

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);

		extent.setSystemInfo("Application", "opencart");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub Module", "Customers");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		extent.setSystemInfo("Environment", "QA");

		String os = testContext.getCurrentXmlTest().getParameter("OS");
		extent.setSystemInfo("Operating System", os);

		String browser = testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);
		
		List<String>includeGroups=testContext.getCurrentXmlTest().getIncludedGroups();
		if(!includeGroups.isEmpty()) {
			extent.setSystemInfo("Group", includeGroups.toString());
		}
	}

	public void onTestSuccess(ITestResult result)
	{
		test = extent.createTest(result.getTestClass().getName()); 
		test.assignCategory(result.getMethod().getGroups());  // to display group in report
		test.log(Status.PASS, "Test Case PASSED is: " + result.getName());
	}

	public void onTestFailure(ITestResult result)
	{
		test = extent.createTest(result.getTestClass().getName()); 
		test.assignCategory(result.getMethod().getGroups());  // to display group in report
		
		test.log(Status.FAIL, "Test Case FAILED cause is: " + result.getName());
		test.log(Status.INFO, result.getThrowable().getMessage());

		try
		{
			String imgPath = new BaseTest().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		}
		catch (Exception e1)
		{
			e1.printStackTrace();
		}
	}

	public void onTestSkipped(ITestResult result)
	{
		test = extent.createTest(result.getTestClass().getName()); 
		test.assignCategory(result.getMethod().getGroups());  // to display group in report
		
		test.log(Status.SKIP, "Test Case SKIPPED is: " + result.getName());
		test.log(Status.INFO, result.getThrowable().getMessage());

		
	}

	public void onFinish(ITestContext testContext)
	{
		extent.flush();

		String pathOfExtentReport = System.getProperty("user.dir") + "\\reports\\" + repName;

		File extentReport = new File(pathOfExtentReport);

		try
		{
			Desktop.getDesktop().browse(extentReport.toURI());
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
//	 ************* Send to email **********************
//		try {
//			 URL url = new URL("file:///" + System.getProperty("user.dir")+ "\\reports\\" + repName);
//
//	    // Create Email
//	    ImageHtmlEmail email = new ImageHtmlEmail();
//
//	    email.setDataSourceResolver(new DataSourceUrlResolver(url));
//
//	    // SMTP Configuration
//	    email.setHostName("smtp.gmail.com");
//	    email.setSmtpPort(465);
//
//	    // Gmail authentication
//	    email.setAuthenticator(
//	            new DefaultAuthenticator(
//	                    "yourgmail@gmail.com",
//	                    "your_app_password"));
//
//	    email.setSSLOnConnect(true);
//
//	    // Sender
//	    email.setFrom("yourgmail@gmail.com");
//
//	    // Subject
//	    email.setSubject("Test Results");
//
//	    // Message
//	    email.setMsg("Please find attached Extent Report");
//
//	    // Receiver
//	    email.addTo("receiver@gmail.com");
//
//	    // Attach report
//	    email.attach(url, "Extent Report", "Automation Test Report");
//
//	    // Send email
//	    email.send();
//
//	    System.out.println("Email sent successfully");
//
//	} catch (Exception e) {
//	    e.printStackTrace();
//	}
//		
	}

}
