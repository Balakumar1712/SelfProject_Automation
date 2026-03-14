import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DemoQa {

	WebDriver driver;
	JavascriptExecutor js;
	Actions action;
	WebDriverWait wait;
	
	@BeforeMethod
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://demoqa.com/tool-tips");
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
	@Test(priority = 2, enabled = false)
	public void toolTiptest(){
//		WebElement widgets = driver.findElement(By.xpath("//*[contains(text(), 'Widgets')]"));
//		widgets.click();
		
		WebElement Datepicker = driver.findElement(By.xpath("//*[contains(text(), 'Widgets')]/following::div[4]/ul/li[3]"));
		wait.until(ExpectedConditions.elementToBeClickable(Datepicker));
		Datepicker.click();
		
		WebElement SelectDate = driver.findElement(By.id("datePickerMonthYearInput"));
		SelectDate.click();
		
		WebElement DatePickerBox = driver.findElement(By.xpath("//div[@class = 'react-datepicker__month-container']"));
		
		if(DatePickerBox.isDisplayed()) {
			System.out.println("Select your Date");
		
		String CurrentDate = "November 2025";
		String Month = "April";
		String Date  = "21";
		String SelectedDate = "04/21/2025";
		
		WebElement getCurrentDate = driver.findElement(By.xpath("//*[@class='react-datepicker__header']/div[1]"));
		System.out.println(getCurrentDate.getText());
		Assert.assertEquals(getCurrentDate.getText(), CurrentDate, "Not Matched");
		
		WebElement slctMonth = driver.findElement(By.xpath("//*[@class= 'react-datepicker__month-select']"));
		Select selectMonth = new Select(slctMonth);
		selectMonth.selectByVisibleText(Month);
		
		WebElement slctDate = driver.findElement(By.xpath("//div[@role= 'option' and contains(text(), "+Date+")]"));
		slctDate.click();
		
		String Datefield =SelectDate.getAttribute("value");
		Assert.assertEquals(Datefield, SelectedDate,"Not Matched");
		}
	}
	
	@Test(priority = 3 , enabled = false)
	public void frames() {
		
		WebElement AFW = driver.findElement(By.xpath("//div[contains(text(), 'Alerts, Frame & Windows')]"));
		AFW.click();
		
		WebElement frames1 = driver.findElement(By.xpath("//span[contains(text(), 'Frames')]/ancestor::li"));
		frames1.click();
		
		WebElement iframe1 = driver.findElement(By.xpath("//iframe[@id='frame1']"));
		driver.switchTo().frame(iframe1);
		
		WebElement sampleHeading = driver.findElement(By.xpath("//h1[@id='sampleHeading']"));
		String textFrame = sampleHeading.getText();
		System.out.println(textFrame);
		
		driver.switchTo().defaultContent();
		WebElement iframe2 = driver.findElement(By.xpath("//iframe[@id='frame2']"));
		driver.switchTo().frame(iframe2);
		
		WebElement sampleHeading2 = driver.findElement(By.xpath("//h1[@id='sampleHeading']"));
		String textFrame2 = sampleHeading2.getText();
		System.out.println(textFrame2);
		
		
	}
	
	@Test(priority =4, enabled = false)
	public void NestedFrame() {
		WebElement AFW = driver.findElement(By.xpath("//div[contains(text(), 'Alerts, Frame & Windows')]"));
		AFW.click();
		
		WebElement Nestedframes = driver.findElement(By.xpath("//span[contains(text(), 'Nested Frames')]/ancestor::li"));
		Nestedframes.click();
		
		WebElement ParentFrame = driver.findElement(By.xpath("//iframe[@id= 'frame1']"));
		WebElement ChildFrame = driver.findElement(By.xpath("//iframe[contains(@srcdoc,'Child Iframe')]"));
		
		driver.switchTo().frame(ParentFrame);
		driver.switchTo().frame(ChildFrame);
		
		driver.switchTo().parentFrame();
		
		WebElement sampleHeading2 = driver.findElement(By.xpath("//body[contains(text(),'Parent frame')]"));
		String textFrame2 = sampleHeading2.getText();
		System.out.println(textFrame2);
		
		
	}
	
	@Test(priority =1)
	public void ParticeForm() {
		WebElement Form = driver.findElement(By.xpath("//div[contains(text(), 'Forms')]"));
		Form.click();
		
		WebElement ParticeForm = driver.findElement(By.xpath("//span[contains(text(), 'Practice Form')]/ancestor::li"));
		ParticeForm.click();
		
		HashMap<String, String> loginData = new HashMap<>();
		loginData.put("firstname", "bala123");
		loginData.put("lastname", "securePass");
		
		driver.findElement(By.id("firstName")).sendKeys(loginData.get("firstname"));
		driver.findElement(By.id("lastName")).sendKeys(loginData.get("lastname"));
			
		
	}
}
