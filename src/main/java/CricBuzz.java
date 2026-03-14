import java.time.Duration;
import java.util.List;
import static org.openqa.selenium.support.locators.RelativeLocator.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CricBuzz {

	WebDriver driver;
	
	
	@Test(alwaysRun = true, enabled = true)//Enable comes first
	public void CricBuzzWeb() {
		
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.manage().window().maximize();
	}
	
	@Test(dependsOnMethods = "CricBuzz.CricBuzzWeb" )
	public void HomePage() {
		
		driver.navigate().to("https://www.cricbuzz.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String win = driver.getWindowHandle();
		System.out.println(win);
		
	}
	
	@Test(dependsOnMethods = "CricBuzz.HomePage")
	public void MenRanking() throws InterruptedException {
		Actions actions = new Actions(driver);
		WebElement rankings = driver.findElement(By.id("rankingDropDown"));
		actions.moveToElement(rankings).perform();
		driver.findElement(By.xpath("//*[contains(text(), 'ICC Rankings - Men')]")).click();
		Thread.sleep(2000);
	}
	
	@Test(dependsOnMethods = "CricBuzz.MenRanking")
	public void TestRanking() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 List<WebElement> Players = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@id=\"page-wrapper\"]/div[3]/div[2]/div/div/div[1]/div[2]/div[2]/div[2]/a")));
	
		 for(WebElement name : Players ) {
			 System.out.println(name.getText());
		 }
		 
	}
	
	@Test(dependsOnMethods = "CricBuzz.TestRanking")	
	public void ODIRanking() {
		
		WebElement Test = driver.findElement(By.xpath("//*[@id='batsmen-tests-tab']"));
		WebElement ODI = driver.findElement(with(By.tagName("a")).toRightOf(Test));
		ODI.click();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500)");
	}
	
	@Test(dependsOnMethods = "CricBuzz.CricBuzzWeb"/*, expectedExceptions = {NoSuchWindowException.class}*/)
	public void teardown() {
		if(driver != null) {
		driver.quit();}
	}
	

}
