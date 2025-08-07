package com.hclTech.login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
 
public class ParametersTest {
	WebDriver driver;
	@BeforeMethod
	public void launchbrowser() throws InterruptedException
	{
		System.setProperty("webdriver.edge.driver", "driverEdge\\msedgedriver.exe");
		 
		 
	    driver = new EdgeDriver();
 
 
		driver.get("https://www.saucedemo.com/");
 
 
		driver.manage().window().maximize();
		System.out.println("Page is launching.");
		Thread.sleep(2000);
	}
	// enter valid credentials
	@Test
	public void testcase1() throws InterruptedException
	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
	}
//	@Test
//	@Parameters({"Username","Password"})
//	public void Test(String Username,String Password)
//	{
//		System.out.println("Username "+ Username);
//		System.out.println("Password "+ Password);
//	}
}
 