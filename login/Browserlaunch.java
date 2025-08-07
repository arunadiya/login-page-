package com.hclTech.login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
 
public class Browserlaunch {
	static WebDriver driver;
	  @Parameters("browser")
	  @BeforeClass
	  public void setup(String browser) {
		  if(browser.equalsIgnoreCase("chrome")) {
			  System.setProperty("webdriver.chrome.driver", "driverj\\chromedriver.exe");
			  driver=new ChromeDriver();
		  }
		  else if(browser.equalsIgnoreCase("edge")) {
			  System.setProperty("webdriver.edge.driver", "driverEdge\\msedgedriver.exe");
			  driver=new EdgeDriver();
		  }
		  else {
		  throw new IllegalArgumentException("Browser not supported");
			  }
		  driver.manage().window().maximize();
			  }
	      @Test
		  public void openApp() {
		  driver.get("https://www.saucedemo.com/v1/");
		  System.out.println("Title: " + driver.getTitle());
			  }
		   @AfterClass
		   public void tearDown() {
		   driver.quit();
			  }
}
 