import java.awt.Window;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Learning extends BaseClass {

	@Test()
	public  void Testing() throws IOException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		Actions action = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
		driver.navigate().to("https://www.ajio.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		String ParentWindow = driver.getWindowHandle();
		System.out.println(ParentWindow);
		
		Set<String> allwindows = driver.getWindowHandles();
		for(String Window : allwindows) {
			if(!Window.equals(ParentWindow)) {
				driver.switchTo().window(Window);
				System.out.println(driver.getTitle());
				driver.close();
			}
		}
		
		List<WebElement> allLinks = driver.findElements(By.name("a"));
		for(WebElement link : allLinks) {
			System.out.println(link.getText());
		}
		
		Wait<WebDriver> wait1 = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(5))
				.ignoring(NoSuchElementException.class);
		Alert alert = driver.switchTo().alert();
		alert.accept();
		alert.dismiss();
		alert.sendKeys("Bala");
		alert.getText();
		
		Select select = new Select(driver.findElement(By.id("country")));
		select.selectByVisibleText("India");
		select.selectByValue("IN");
		select.selectByIndex(1);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500)");
		js.executeScript("arguments[0].scrollIntoView(true)", driver.findElement(By.id("footer")));
		js.executeScript("arguments[0].click()", driver.findElement(By.id("submit")));
		
		action.moveToElement(driver.findElement(By.id("menu"))).perform();
		action.keyDown(Keys.CONTROL).click(driver.findElement(By.id("link"))).keyUp(Keys.CONTROL).perform();
		
		driver.switchTo().frame("frame1");
		driver.switchTo().defaultContent();
		
		TakesScreenshot  ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("C:\\Users\\Bala\\Desktop\\screenshot.png");
		FileUtils.copyFile(src, dest);
		
		try{
			driver.findElement(By.id("nonExistingElement")).click();
		}
		catch(NoSuchElementException e) {
			System.out.println("Element not found");
			System.out.println(e.getMessage());
		}
		
		driver.findElement(By.id("nonExistingElement")).getText();
		WebElement element = driver.findElement(By.id("username"));
		String placeholder = element.getAttribute("placeholder");
		System.out.println("Placeholder text: " + placeholder);
		
		HashMap<String, String> UserData = new HashMap<>();
		UserData.put("Username", "Bala");
		driver.findElement(By.id("username")).sendKeys(UserData.get("Username"));

	}

}
