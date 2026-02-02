package utilities;

import java.io.File;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

//This class implements ITestListener interface of TestNG
//ITestListener helps us listen to test execution events
//like test start, success, failure, skip, etc.
public class ExtentListenerClass implements ITestListener {

 // ExtentSparkReporter is responsible for generating HTML report
 // It defines where and how the report will be created
 ExtentSparkReporter htmlReporter;

 // ExtentReports is the main class of Extent Report
 // It manages report execution and test logs
 ExtentReports reports;

 // ExtentTest is used to create and log individual test cases
 ExtentTest test;

 // This method is used to configure Extent Report settings
 // It will be called only once when execution starts
 public void configureReports()
 {
     // Create HTML report with given file name
     htmlReporter = new ExtentSparkReporter("ExtentReports/ExtentReportListenerDemo01.html");

     // Create object of ExtentReports
     reports = new ExtentReports();

     // Attach HTML reporter to ExtentReports
     reports.attachReporter(htmlReporter);

     // Add system information to the report
     reports.setSystemInfo("Machine : ", "TestPC01");
     reports.setSystemInfo("OS : ", "Win10");
     reports.setSystemInfo("Browser : ", "Chrome");
     reports.setSystemInfo("User : ", "Anant99qa");

     // Configure report appearance
     htmlReporter.config().setDocumentTitle("Extent Report Demo");
     htmlReporter.config().setReportName("Extent Report Name");

     // Set report theme (DARK or STANDARD)
     htmlReporter.config().setTheme(Theme.DARK);
 }

 // This method runs once before any test starts
 // It is triggered when TestNG execution starts
 public void onStart(ITestContext Result)
 {
     // Call report configuration method
     configureReports();

     // Print execution start message in console
     System.out.println("on start method invoked : " + Result.getName());
 }

 // This method runs once after all tests are executed
 // It is used to flush and save the report
 public void onFinish(ITestContext Result)
 {
     System.out.println("on finished method invoked : " + Result.getName());

     // Flush writes all test information into the report
     reports.flush();
 }

 // This method runs when a test case passes
 public void onTestSuccess(ITestResult Result)
 {
     System.out.println("on test success method invoked : " + Result.getName());

     // Create a test entry in Extent Report with test name
     test = reports.createTest(Result.getName());

     // Mark test as PASS with green label
     test.log(
         Status.PASS,
         MarkupHelper.createLabel(
             "Name of Passed Test Case : " + Result.getName(),
             ExtentColor.GREEN
         )
     );

     // Build screenshot path using project directory
     String screenshotpath =
         System.getProperty("user.dir") + "\\screenshots\\" + Result.getName() + ".png";

     // Create File object to check screenshot existence
     File screenshotfile = new File(screenshotpath);

     // If screenshot exists, attach it to the report
     if (screenshotfile.exists())
     {
         test.pass(
             "Captured screenshot is below : " +
             test.addScreenCaptureFromPath(screenshotpath)
         );
     }
 }

 // This method runs when a test case fails
 public void onTestFailure(ITestResult Result)
 {
     System.out.println("on test failure method invoked : " + Result.getName());

     // Create test entry for failed test
     test = reports.createTest(Result.getName());

     // Mark test as FAIL with red label
     test.log(
         Status.FAIL,
         MarkupHelper.createLabel(
             "Name of Failed Test Case : " + Result.getName(),
             ExtentColor.RED
         )
     );
 }

 // This method runs when a test case is skipped
 public void onTestSkipped(ITestResult Result)
 {
     System.out.println("on test skip method invoked : " + Result.getName());

     // Create test entry for skipped test
     test = reports.createTest(Result.getName());

     // Mark test as SKIP with yellow label
     test.log(
         Status.SKIP,
         MarkupHelper.createLabel(
             "Name of Skipped Test Case : " + Result.getName(),
             ExtentColor.YELLOW
         )
     );
 }

 // This method runs just before a test starts executing
 public void onTestStart(ITestResult Result)
 {
     System.out.println("on test start method invoked : " + Result.getName());
 }

 // This method is rarely used
 // It runs when test fails but still within success percentage
 public void onTestFailedButWithinSuccessPercentage(ITestResult Result)
 {
     // Not implemented
 }
}
