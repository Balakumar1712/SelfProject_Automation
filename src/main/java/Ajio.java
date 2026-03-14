import org.testng.annotations.Test;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Ajio {

    /** Shared WebDriver instance used across the test methods. */
    WebDriver driver;

    /**
     * Launches a Chrome browser and navigates to the Ajio homepage.
     *
     * <p>This is the first test in the sequence and marked alwaysRun=true to attempt
     * to start the browser even if prior configuration methods fail.
     *
     * The method uses WebDriverManager to ensure the ChromeDriver binary is available.
     */
    @Test(priority = 1, alwaysRun = true)
    public void AjioWeb() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // Navigate to Ajio and maximize the window for consistent layout
        driver.navigate().to("https://www.ajio.com");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());

    }

    /**
     * Opens the Ajio login/signup modal.
     *
     * <p>This test depends on {@link #AjioWeb()} since it requires the browser and
     * page to be available. It sets a short implicit wait before locating the
     * login element by id.
     */
    @Test(dependsOnMethods ="AjioWeb", priority = 2)
    public void Signup() {

        // Short implicit wait for element availability
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        WebElement joinAjio = driver.findElement(By.id("loginAjio"));
        joinAjio.click();
    }

    /**
     * Fills the mobile number field on the authentication modal and submits.
     *
     * <p>This test depends on {@link #Signup()} and is configured to run twice
     * (invocationCount = 2) to demonstrate repeated submissions. The total allowed
     * time for each invocation is controlled by invocationTimeOut.
     *
     * @throws InterruptedException when Thread.sleep is interrupted (kept for parity with original code)
     */
    @Test(dependsOnMethods = "Signup", invocationCount = 2, invocationTimeOut = 20000)
    public void AuthPage() throws InterruptedException {

        // Generate a pseudo-random mobile number starting with 9 and 10 digits long
        Random random = new Random();
        String mobile = "9" + String.format("%09d", random.nextInt(1000_000_000));

        try {
            // Wait for the login modal to be visible before interacting with it
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='modal-login-container']")));
        }
        catch(NoSuchElementException e) {
            // Log a helpful message but continue; subsequent findElement may still fail
            System.out.println("Login modal not found: " + e.getMessage());
        }

        // Locate the mobile input field relative to its label and enter the generated number
        WebElement inputField = driver.findElement(By.xpath("//label[@for = 'mobileNumber']/following-sibling::input[@name='username']"));
        inputField.clear();
        inputField.sendKeys(mobile);

        // Submit the form and give the page a short pause for any resulting UI change
        driver.findElement(By.xpath("//input[@type = 'submit']")).click();
        Thread.sleep(4000);
    }

}