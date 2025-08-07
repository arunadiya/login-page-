package com.hclTech.login;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testingjunit {
		
		 
			WebDriver driver;
		 
			@BeforeEach
		 
			void setup() throws InterruptedException {
		 
				System.setProperty("webdriver.chrome.driver", "driverj\\chromedriver.exe");
		 
				driver=new ChromeDriver();
		 
				driver.get("https://www.saucedemo.com/");
		 
				driver.manage().window().maximize();
		 
				System.out.println("Opened");
		 
				Thread.sleep(2000);
		 
			}
		 
			@Test
		 
			void testing() {
		 
			WebElement a=driver.findElement(By.xpath("//*[@id=\"user-name\"]"));
		 
			a.sendKeys("standard_user");
		 
			WebElement b=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		 
			b.sendKeys("secret_sauce");
		 
			driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		 
			}
		 
			@AfterEach
		 
			void close() {
		 
				driver.close();
		 
				System.out.println("Closed");
		 
			}
		 

	}


