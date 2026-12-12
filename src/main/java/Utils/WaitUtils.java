package Utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	
	private WebDriverWait waits;
	
	public WaitUtils(WebDriver driver)
	{
	waits= new WebDriverWait(driver,Duration.ofSeconds(20))	;
	}
	// Reusable wait for visibility
	
	public void waitForElement(WebElement element)
	{
		waits.until(ExpectedConditions.visibilityOf(element));
	}
	 // Reusable wait for clickability
	public void waitforClickable(WebElement element)
	{
		waits.until(ExpectedConditions.elementToBeClickable(element));
	}

}
