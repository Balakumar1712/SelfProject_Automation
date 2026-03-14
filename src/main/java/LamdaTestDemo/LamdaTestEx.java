package LamdaTestDemo;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LamdaTestEx {

	@Test
	public void LoginTest() throws MalformedURLException {
		EdgeOptions browserOptions = new EdgeOptions();
		browserOptions.setPlatformName("Windows 10");
		browserOptions.setBrowserVersion("dev");
		
		HashMap<String, Object> ltOptions = new HashMap<String, Object>();
		ltOptions.put("username", "balakumar59192");
		ltOptions.put("accessKey", "LT_nGBqdkU5AsJld5MPpgEm0wEn1T2qDmQpZ8fRB31GnI3OGMA");
		ltOptions.put("build", "SeleniumBuild");
		ltOptions.put("project", "Selenium");
		ltOptions.put("w3c", true);
		ltOptions.put("plugin", "java-java");
		browserOptions.setCapability("LT:Options", ltOptions);
		
	
		HashMap<String, String> testData = new HashMap<String, String>();
		testData.put("FirstName", "Bala");
		testData.put("LastName", "kumar");
		testData.put("Email", "bala@gmail.com");
		testData.put("MobileNumber", "9933441133");
		
		
		WebDriver driver = new RemoteWebDriver(new URL("https://hub.lambdatest.com/wd/hub"), browserOptions);
		driver.get("https://demoqa.com");
	
		Assert.assertEquals(driver.getTitle(), "DEMOQA"); 
		
		driver.findElement(By.xpath("//h5[text() = 'Forms']")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text() = 'Practice Form']"))).click();
		
		driver.findElement(By.id("firstName")).sendKeys(testData.get("FirstName"));
		driver.findElement(By.id("lastName")).sendKeys(testData.get("LastName"));
		driver.findElement(By.id("userEmail")).sendKeys(testData.get("Email"));
		driver.findElement(By.id("userNumber")).sendKeys(testData.get("MobileNumber"));
		
		driver.quit();
	}

}
