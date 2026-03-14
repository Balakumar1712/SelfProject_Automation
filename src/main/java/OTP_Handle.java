import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import io.github.bonigarcia.wdm.WebDriverManager;

public class OTP_Handle {

	@Test(priority = 2, invocationCount = 2, threadPoolSize = 2)
	public void AmazonSearch() throws FileNotFoundException, IOException {
		
		 try (FileInputStream fis = new FileInputStream("TestData.xls");
	             Workbook workbook = new HSSFWorkbook(fis)) {

	            Sheet sheet = workbook.getSheet("LoginData");
	            String username = sheet.getRow(1).getCell(0).getStringCellValue();
	            String password = sheet.getRow(1).getCell(1).getStringCellValue();

	            System.out.println("Username: " + username);
	            System.out.println("Password: " + password);

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://www.amazon.in");
		driver.manage().window().maximize();
		
		SearchProduct(driver);
		
		driver.close();
		 }
	}
	
	@Test(priority = 1, timeOut = 10000)
	public void AmazonCart() {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://www.amazon.in");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		 try {
	            WebElement submitButton = driver.findElement(By.xpath("//*[@type='submit']"));
	            submitButton.click();
	        } catch (NoSuchElementException e) {
	            System.out.println("Submit button not found.");
	        }
		
		driver.findElement(By.id("nav-cart-count-container")).click();
		
		driver.quit();

	}
	
	public static void SearchProduct(WebDriver driver) {
		
			String productname = "stand for desk";
		 try {
	            WebElement submitButton = driver.findElement(By.xpath("//*[@type='submit']"));
	            submitButton.click();
	        } catch (NoSuchElementException e) {
	            System.out.println("Submit button not found." + e.getMessage());
	        }

		WebElement Searchbox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		Searchbox.sendKeys("Mobile");
		
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@role='row']//span")));

	        for (WebElement item : items) {
	            System.out.println(item.getText());
	            String itemText = item.getText();
	            if(itemText.contains(productname)) {
	            	item.click();
	            	break;
	            }
	        }
		
				


	}
}
