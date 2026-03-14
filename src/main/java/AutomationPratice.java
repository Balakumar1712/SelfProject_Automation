import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import Util.DataUtils;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AutomationPratice {
	

	@Parameters({"UserName", "Password", "ConfrimPassword", "browser"})
	@Test(enabled = false)
	public static void main(String UserName, String Password, String ConfrimPassword, String browser) {
		
		RemoteWebDriver driver = null;
		switch(browser) {
		case "Chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			break;
		case "Edge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;
		default:
			System.out.println("Browser not launch");
			break;
		}

		driver.navigate().to("https://practice.expandtesting.com/register");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500)");
		
		driver.findElement(By.id("username")).sendKeys(UserName);
		driver.findElement(By.id("password")).sendKeys(Password);
		driver.findElement(By.id("confirmPassword")).sendKeys(ConfrimPassword);
		
		driver.quit();
		
	}
	
	@Test(dataProvider = "Data", dataProviderClass = DataUtils.class)
	public static void DataProvider(String data[])
	{
		
		WebDriver driver;
			
		WebDriverManager.chromedriver().setup(); 
		driver = new ChromeDriver();
		
		driver.navigate().to("https://practice.expandtesting.com/register");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500)");
		
		driver.findElement(By.id("username")).sendKeys(data[0]);
		driver.findElement(By.id("password")).sendKeys(data[1]);
	//	driver.findElement(By.id("confirmPassword")).sendKeys(ConfrimPassword);
		
		driver.quit();
		
	}

}
