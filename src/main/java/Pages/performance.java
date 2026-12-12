
package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.WaitUtils;

public class performance {

    private WebDriver driver;
    private WaitUtils waitutils;
    private WebDriverWait wait;

    public performance(WebDriver driver) {

        this.driver = driver;
        waitutils = new WaitUtils(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[normalize-space()='Configure']")
    WebElement configure;

    public void selectConfigureOption(String optionname) {

        wait.until(ExpectedConditions.elementToBeClickable(configure));

        configure.click();

        // Wait for dropdown options to become visible
        By optionsLocator = By.cssSelector(
            ".oxd-topbar-body-nav-tab-link"
        );

        List<WebElement> options = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(
                optionsLocator
            )
        );

        boolean found = false;

        for (WebElement option : options) {

            String optionText = option.getText().trim();

            System.out.println("Available option: " + optionText);

            if (optionText.equalsIgnoreCase(optionname)) {

                wait.until(
                    ExpectedConditions.elementToBeClickable(option)
                );

                option.click();

                found = true;
                break;
            }
        }

        if (!found) {
            throw new RuntimeException(
                "Configure option not found: " + optionname
            );
        }
    }
}
