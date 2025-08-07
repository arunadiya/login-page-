package com.hclTech.login;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
	 
	public class extentmanager {
		private static ExtentReports extent;
		public static ExtentReports getReportObject() 
		{
		if (extent == null) {
		String path = System.getProperty("user.dir") + "/rep/flipkart_automation_report.html";	 
		ExtentSparkReporter reporter = new ExtentSparkReporter (path);
		reporter.config().setReportName("Flipkart Automation Report");
		reporter.config().setDocumentTitle("Test Results");
		extent = new ExtentReports();
		extent.attachReporter (reporter);
		extent.setSystemInfo("Tester", "Mukesh");
		}
		return extent;
		}
	 
		
	}