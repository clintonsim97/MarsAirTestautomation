package StepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Hooks {

    public static WebDriver driver;

    // This runs before every Scenario
    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();  // Ensures correct driver version
        driver = new ChromeDriver();              // Launch Chrome
        driver.manage().window().maximize();      // Maximize the window
    }

    // This runs after every Scenario
    @After
    public void tearDown() throws InterruptedException {
        if (driver != null) {
        	Thread.sleep(3000);
            driver.quit();                        // Close the browser
        }
    }
}
