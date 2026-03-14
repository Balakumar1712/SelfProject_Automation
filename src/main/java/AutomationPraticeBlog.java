import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutomationPraticeBlog {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		
		WebElement name = driver.findElement(By.id("name"));
		name.sendKeys("Bala");
		
		WebElement eMail = driver.findElement(RelativeLocator.with(By.tagName("input")).below(name));
		eMail.sendKeys("balakumar59192@gmail.com");
		
		WebElement phone = driver.findElement(By.xpath("//label[text()= 'Phone:']/following-sibling::input"));
		phone.sendKeys("123467890");
		
		WebElement gender = driver.findElement(By.xpath("//label[text() ='Male']"));
		WebElement genderradio = driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(gender));
		genderradio.click();
		
		List<WebElement> countryOptions = driver.findElements(By.xpath("//select[@id= 'country']/option"));
		for(WebElement countryLst : countryOptions) {
			System.out.println(countryLst.getText());
		    String countryText = countryLst.getText();
		
		if(countryText.contains("India")) {
			WebElement countryDropdown = driver.findElement(By.id("country"));
			Select select = new Select(countryDropdown);
			select.selectByVisibleText("India");
			break;
		}
		}
		
		WebElement DyButton = driver.findElement(By.xpath("//button[@name = 'start']"));
		DyButton.click();
		
		Thread.sleep(5000);
		WebElement ChButton = driver.findElement(By.xpath("//button[@name = 'start' or @name = 'stop']"));
		ChButton.click();
		
		WebElement simpleAlert = driver.findElement(By.xpath("//button[@id='alertBtn']"));
		simpleAlert.click();
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		WebElement ConfirmAlert = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("confirmBtn")));
		ConfirmAlert.click();
		alert.dismiss();
		
		String ExpMssg= "You pressed Cancel!";
		WebElement confirmMssg = driver.findElement(By.xpath("//p[@id= 'demo']"));
		Assert.assertEquals(confirmMssg.getText(), ExpMssg, "Matched");
		
		String Parentwindow = driver.getWindowHandle();
		System.out.println("Parentwindow"+ Parentwindow);
		
		WebElement PopupWindows = driver.findElement(By.id("PopUp"));
		PopupWindows.click();
		Set<String> MultiWindows = driver.getWindowHandles();
		System.out.println("ChidWindows"+ MultiWindows);
		
		for (String windowHandle : MultiWindows) {
		    if (!windowHandle.equals(Parentwindow)) {
		        driver.switchTo().window(windowHandle);
		        driver.close(); // closes the child window
		    }}
		
		driver.switchTo().window(Parentwindow);
		
		WebElement SaticWebTable = driver.findElement(By.xpath("//h2[contains(text(), 'Static Web Table')]"));
		js.executeScript("arguments[0].scrollIntoView(true);", SaticWebTable);
		
		List<WebElement> authors = driver.findElements(By.xpath("//table/tbody/tr/td[2]"));
		int maxRows = 5;
		int count = 0;
		for (WebElement row : authors) {
		    if (count++ >= maxRows) break;
		    System.out.println(row.getText());
		}



	}

}
