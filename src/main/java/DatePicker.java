import java.text.NumberFormat;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import static org.openqa.selenium.support.locators.RelativeLocator.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DatePicker {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		
		try {driver.findElement(By.xpath("//*[@class=\"commonModal__close\"]")).click();}
		catch (NoSuchElementException e) {
            System.out.println("Submit button not found.");
        }
		
		WebElement departure =driver.findElement(By.xpath("//label[@for='departure']/span"));
		departure.click();

		WebElement nextMonth =driver.findElement(By.xpath("//*[@role='grid'][2]"));
		
		if(nextMonth.isDisplayed()) {
		
		List<WebElement> priceElement = driver.findElements(By.xpath("//*[@role='grid'][2]//p[@class=' todayPrice']"));
		
		int minPrice = Integer.MAX_VALUE; 
		for(WebElement PriceList: priceElement) {
			String priceText = PriceList.getText().replaceAll("[^\\d]", "");
		    if (!priceText.isEmpty()) {
		        int price = Integer.parseInt(priceText);
		        if (price < minPrice) {
		            minPrice = price;
		        }
		    }
		}

		System.out.println("Least ="+ minPrice);
		
		String formatted = NumberFormat.getInstance().format(minPrice);
		System.out.println(formatted); // Output: 1,000

	
		WebElement selectDate = driver.findElement(By.xpath("//p[@class= ' todayPrice' and contains(text(), '"+formatted+"')]//parent::p"));
		selectDate.click();


		}
	}

}
