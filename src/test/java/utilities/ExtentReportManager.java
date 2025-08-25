package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener {
	public ExtentSparkReporter sparkReporter; // to design the UI of the report
	public ExtentReports extentReport; // To populate common info on the report
	public ExtentTest testCaseReport; // creating test case entries in the report and update the status of test
										// methods
	String reportName;

	public void onStart(ITestContext context) {

		/*
		 * SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		 * Date date = new Date(); String currentDateTimeStamp =
		 * dateFormat.format(date);
		 */

		String dateTimeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		reportName = "Test-Report-" + dateTimeStamp + ".html";

		sparkReporter = new ExtentSparkReporter("../AutomationFrameworkProject2/reports/" + reportName);
		sparkReporter.config().setDocumentTitle("Automation Testing");
		sparkReporter.config().setReportName("Functional Testing");
		sparkReporter.config().setTheme(Theme.DARK);

		extentReport = new ExtentReports();
		extentReport.attachReporter(sparkReporter);
		extentReport.setSystemInfo("Computer Name", "localhost");
		extentReport.setSystemInfo("Environment", "QA");
		extentReport.setSystemInfo("User Name", System.getProperty("user.name"));

		String getOSName = context.getCurrentXmlTest().getParameter("OS");
		extentReport.setSystemInfo("Operating System", getOSName);

		String getBrowserName = context.getCurrentXmlTest().getParameter("browser");
		extentReport.setSystemInfo("Browser Name", getBrowserName);

		List<String> includedGroups = context.getCurrentXmlTest().getIncludedGroups();
		if (!includedGroups.isEmpty())
			extentReport.setSystemInfo("Included groups", includedGroups.toString());
	}

	public void onTestSuccess(ITestResult result) {
		testCaseReport = extentReport.createTest(result.getTestClass().getName()); // create new entry on the report
		testCaseReport.assignCategory(result.getMethod().getGroups()); // to display group name on the report
		testCaseReport.log(Status.PASS, "The test PASSED is:" + result.getName()); // update status pass/fail/skip
	}

	public void onTestFailure(ITestResult result) {
		testCaseReport = extentReport.createTest(result.getTestClass().getName());
		testCaseReport.assignCategory(result.getMethod().getGroups());

		testCaseReport.log(Status.FAIL, "The test FAILED is:" + result.getName());
		testCaseReport.log(Status.FAIL, "The test case FAILED bcoz:" + result.getThrowable().getMessage());

		try {
			String screenShotPath = new BaseClass().captureScreen(result.getName());
			testCaseReport.addScreenCaptureFromPath(screenShotPath);
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}

	public void onTestSkipped(ITestResult result) {
		testCaseReport = extentReport.createTest(result.getTestClass().getName());
		testCaseReport.assignCategory(result.getMethod().getGroups());
		testCaseReport.log(Status.SKIP, "The test SKIPPED is:" + result.getName());
		testCaseReport.log(Status.INFO, "The test case SKIPPED bcoz:" + result.getThrowable().getMessage());
	}

	public void onFinish(ITestContext context) {
		extentReport.flush();
		
		
		// To open extent report automatically
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		String pathOfExtentReport = "../AutomationFrameworkProject2/reports/" + reportName;
		File extentReport = new File(pathOfExtentReport);
		
		try {
			Desktop.getDesktop().browse(extentReport.toURI());
		}catch (IOException e) {
			e.printStackTrace();
		}
		
		
		
		// To send the report as a email automatically
		/*
		try { 
		    URL url = new URL("file://"+System.getProperty("user.dir")+"\\reports\\"+repName);

		    // Create the email message
		    ImageHtmlEmail email = new ImageHtmlEmail();
		    email.setDataSourceResolver(new DataSourceUrlResolver(url));
		    email.setHostName("smtp.googlemail.com");
		    email.setSmtpPort(465);
		    email.setAuthenticator(new DefaultAuthenticator("arunankannan1989@gmail.com","password"));
		    email.setSSLOnConnect(true);
		    email.setFrom("arunankannan1989@gmail.com"); //Sender
		    email.setSubject("Test Results");
		    email.setMsg("Please find Attached Report....");
		    email.addTo("pavankumar.busyqa@gmail.com"); //Receiver
		    email.attach(url, "extent report", "please check report...");
		    email.send(); // send the email
		}
		catch(Exception e) { 
		    e.printStackTrace(); 
		}
		*/

	}

}
