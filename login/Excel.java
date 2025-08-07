package com.hclTech.login;
import org.testng.annotations.*;
import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
 
import java.io.*;
import java.time.Duration;
 
public class Excel {
    WebDriver driver;
 
    @BeforeClass
    public void setup() {
 
    	System.setProperty("webdriver.edge.driver","C:\\Users\\r-aruna\\Downloads\\edgedriver_win64\\msedgedriver.exe");
    	driver = new EdgeDriver();
 
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }
 
    @Test
    public void runLoginTestsFromExcel() throws IOException {
        String excelFilePath = "C:\\Users\\r-aruna\\Downloads\\login_test_data.xlsx";
        FileInputStream fis = new FileInputStream(excelFilePath);
 
        try (Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);
 
            for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                if (row == null) continue;
 
                String username = row.getCell(0).toString();
                String password = row.getCell(1).toString();
                String expectedResult = row.getCell(2).toString();
 
                testLogin(username, password, expectedResult);
            }
        }
    }
 
    public void testLogin(String username, String password, String expectedResult) {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).clear();
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
 
        boolean loginSuccess = driver.getCurrentUrl().contains("inventory.html");
 
        if (expectedResult.equalsIgnoreCase("success")) {
            assert loginSuccess : "Expected success but login failed for user: " + username;
        } else {
            assert !loginSuccess : "Expected failure but login succeeded for user: " + username;
        }
 
        // Optional: logout if login was successful
        if (loginSuccess) {
            driver.findElement(By.id("react-burger-menu-btn")).click();
            driver.findElement(By.id("logout_sidebar_link")).click();
        }
    }
 
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
 	