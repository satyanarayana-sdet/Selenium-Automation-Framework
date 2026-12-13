
package Base;

import Utils.ConfigReader;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Base {

    protected WebDriver driver;
    protected WebDriverWait waits;

    protected ConfigReader config = new ConfigReader();

    @BeforeMethod
    public void setup() {

        String browser = config.getProperty("browser");

        if (browser.equalsIgnoreCase("Chrome")) {

            driver = new ChromeDriver();

        } else if (browser.equalsIgnoreCase("firefox")) {

            driver = new FirefoxDriver();

        } else if (browser.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();

        } else {

            throw new IllegalArgumentException(
                "Invalid Browser: " + browser
            );
        }

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .pageLoadTimeout(Duration.ofSeconds(30));

        driver.get(config.getProperty("url"));

        waits = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );
    }

    @AfterMethod
    public void teardown() {

        if (driver != null) {

            driver.quit();
            driver = null;
        }
    }
}
