import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class KeyBoardActionDemo {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://text-compare.com/");
		
		String Input = "My sample test";
		WebElement textField1 = driver.findElement(By.xpath("//textarea[@id= 'inputText1']"));
		textField1.sendKeys(Input);
		
		Actions action = new Actions(driver);
		action.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		action.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		
		WebElement textField2 = driver.findElement(By.xpath("//textarea[@id= 'inputText1']/following::textarea"));
		textField2.click();
		
		action.keyDown(Keys.CONTROL).sendKeys("V").perform();
		String Input2 = textField2.getAttribute("value");
		System.out.println(Input2);
//		
//		action.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
//		action.keyDown(Keys.DELETE).perform();

	}

}
