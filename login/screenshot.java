package com.hclTech.login;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
 
import java.io.File;
 
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
 
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
//import com.hclTech.report.ExtentManager;
 
public class screenshot {
 
public void takeScreenshot(String fileName) {
    try {
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File("C:\\Users\\r-aruna\\Downloads\\pics" + fileName + ".png");
        FileHandler.copy(srcFile, destFile);
        test.info("Screenshot saved: " + destFile.getAbsolutePath());
    } catch (Exception e) {
        test.warning("Failed to capture screenshot: " + e.getMessage());
    }
}
 
    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;
 
    @BeforeMethod
    public void setUp() {
        extent =extentmanager.getReportObject();
        System.setProperty("webdriver.edge.driver","C:\\Users\\r-aruna\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
        System.out.println("Browser launched and navigated to login page.");
    }
 
    @Test
    public void login1() throws InterruptedException {
    	test = extent.createTest("Login with Invalid Credentials");
    	try {
    		driver.findElement(By.id("user-name")).clear();
    		driver.findElement(By.id("password")).clear();
    		driver.findElement(By.id("user-name")).sendKeys("invalid_user");
    		driver.findElement(By.id("password")).sendKeys("invalid_pass");
    		driver.findElement(By.id("login-button")).click();
    		Thread.sleep(1000);
    		takeScreenshot("InvalidLogin");
    		test.pass("Invalid login attempted.");
    	} catch (Exception e) {
    		takeScreenshot("InvalidLoginError");
    		test.fail("Test failed: " + e.getMessage());
    	}
    }
 
    @Test
    public void login2() throws InterruptedException {
    	test = extent.createTest("Login with Valid Credentials");
    	try {
    		driver.findElement(By.id("user-name")).clear();
    		driver.findElement(By.id("password")).clear();
    		driver.findElement(By.id("user-name")).sendKeys("standard_user");
    		driver.findElement(By.id("password")).sendKeys("secret_sauce");
    		driver.findElement(By.id("login-button")).click();
    		Thread.sleep(1000);
    		takeScreenshot("ValidLogin");
    		test.pass("Valid login successful.");
    	} catch (Exception e) {
    		takeScreenshot("ValidLoginError");
    		test.fail("Test failed: " + e.getMessage());
    	}
    }
 
    
    
    
    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
 
 