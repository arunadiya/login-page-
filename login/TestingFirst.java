package com.hclTech.login;
import org.openqa.selenium.WebDriver;
//import org.junit.Ignore;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterSuite;

//import org.testng.annotations.AfterSuite;
 
 
import org.testng.annotations.BeforeSuite;
 
 
import org.testng.annotations.Test;
 
public class TestingFirst {
 
	WebDriver driver;
	@BeforeSuite
 
	public void launchbrowser()
	{
 
		System.setProperty("webdriver.edge.driver", "driverEdge\\msedgedriver.exe");
 
 
	    driver = new EdgeDriver();
 
 
		driver.get("https://www.saucedemo.com/");
 
 
		driver.manage().window().maximize();
 
	}
 
 
	@Test
 
 
	public void testcase1() throws InterruptedException
 
	{
 
 
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
 
 
	}
	//@Ignore
	//@Test
	public void testcase2()
	{
		
	}
 
 
 
	@AfterSuite
 
 
	public void close() {
 
 
		driver.close();
 
 
	}
 
 
}
 



	
