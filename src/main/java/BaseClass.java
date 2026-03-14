import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	WebDriver driver;
		@BeforeMethod
	public void LanuchBrowser() {
		// Reduce noisy selenium and OpenTelemetry logs (suppress INFO)
		LogManager.getLogManager().getLogger("").setLevel(Level.WARNING); // root logger
		Logger.getLogger("org.openqa.selenium").setLevel(Level.WARNING);
		Logger.getLogger("io.opentelemetry").setLevel(Level.WARNING);

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		
		driver.navigate().to("https://www.amazon.in");
		driver.manage().window().maximize();

	}
		@AfterMethod
		public void TearDown() {
			if (driver != null) {
				driver.quit();
			}

		}

}