package com.util_practice;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentListener_Practice implements ITestListener  {
	
	// this is class provided by ExtentReports libary to genarte html reports and it will define where hpw the reports will generate
	static ExtentSparkReporter sparkRepoter ;
	
	// class provided by extet report liabry to manage the report execution and logs 
	static ExtentReports report;
	  
	  // to craete and and log indivual tet case
	static  ExtentTest test;
	
	  
	  // method to configure extent reports settings 
	  // it will called only once when execution starts
	  public void configureReports()
	  {
		  // craete html report with given name
		  sparkRepoter = new ExtentSparkReporter("ExtentReportListener.html");
		  
		  report= new ExtentReports();
		  
		  report.attachReporter( sparkRepoter);
		  
		  //system information
		  report.setSystemInfo("Machine", "HPNotebook");
		  report.setSystemInfo("browser", "chrome");
		  
		  // configure report appearnace
		  sparkRepoter.config().setDocumentTitle("ExtentReportDemo");
		  sparkRepoter.config().setReportName("ReportExtent");
		  
		  sparkRepoter.config().setTheme(Theme.DARK);
		  
		  
	  }
	  
	  public void onStart(ITestContext Result)
	  {
		  configureReports();
		  System.out.println("on start method invoked : " + Result.getName());
	  }
	  public void onFinish(ITestContext Result)
	  {
		  System.out.println("onfinish  method invoked : " + Result.getName());
		  report.flush();
	  }
	  public void onTestStart(ITestResult Result)
	  {
		  System.out.println("on Test start method invoked : " + Result.getName());  
	  }
	  public void OnTestSuccess(ITestResult Result)
	  {
		  
	  }
	  public void onTestFailure(ITestResult Result)
	  {
		  
	  }
	  public void onTestSkipped(ITestResult Result)
	  {
		  
	  }
	  

}
