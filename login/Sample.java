package com.hclTech.login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

//import org.testng.annotations.AfterSuite;
 
 
//import org.testng.annotations.BeforeSuite;
 
 
import org.testng.annotations.Test;
 
public class Sample {
 
	WebDriver driver;
	@BeforeMethod
 
	public void launchbrowser()
	{
 
		System.setProperty("webdriver.edge.driver", "driverEdge\\msedgedriver.exe");
 
 
	    driver = new EdgeDriver();
 
 
		driver.get("https://www.saucedemo.com/");
 
 
		driver.manage().window().maximize();
 
	}
 
	@Test(dependsOnMethods= {"testcase1"})
 
	public void testcase1() throws InterruptedException
 
	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		
		
		Thread.sleep(2000);
 
 
	}
	@Test
	 
	 
	public void testcase2() throws InterruptedException
 
	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret.sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		
		Thread.sleep(2000);
 
 
	}
	@Test
	 
	 
	public void testcase3() throws InterruptedException
 
	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret.sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		
		Thread.sleep(2000);
 
 
	}
	@Test
	 
	 
	public void testcase4() throws InterruptedException
 
	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		
		Thread.sleep(2000);
 
 
	}
	@Test
	 
	 
	public void testcase5() throws InterruptedException
 
	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
 
 
	}
}