
package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.WaitUtils;

public class Dashboard {

    private WebDriver driver;
    private WaitUtils waitutils;
    private WebDriverWait wait;

    private Login_Page lg;

    public Dashboard(WebDriver driver) {

        this.driver = driver;

        waitutils = new WaitUtils(driver);

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "input[placeholder='Search']")
    WebElement searchbox;

    @FindBy(css = "button[role='none']")
    WebElement Back;

    @FindBy(css = ".oxd-userdropdown-tab")
    WebElement profile;

    @FindBy(css = "input[placeholder='Type for hints...']")
    WebElement searchtrack;


    // Search menu

    public void search(String menuName) {

        waitutils.waitForElement(searchbox);

        searchbox.clear();

        searchbox.sendKeys(menuName);

        List<WebElement> results =
            driver.findElements(By.cssSelector("li"));

        boolean found = false;

        for (WebElement result : results) {

            if (result.getText().trim()
                    .equalsIgnoreCase(menuName)) {

                System.out.println(
                    "Clicking the " + menuName + " link"
                );

                result.click();

                found = true;

                break;
            }
        }

        if (!found) {

            throw new RuntimeException(
                "Menu not found: " + menuName
            );
        }

        wait.until(
            ExpectedConditions.visibilityOf(searchtrack)
        );
    }


    // Open profile dropdown

    public void openProfileDropdown() {

        waitutils.waitforClickable(profile);

        Actions action = new Actions(driver);

        action.moveToElement(profile)
              .click()
              .perform();
    }


    // Select profile menu option

    public void clickProfileMenuOption(String optionName) {

        openProfileDropdown();

        List<WebElement> menuItems =
            driver.findElements(
                By.cssSelector(".oxd-dropdown-menu li")
            );

        boolean found = false;

        for (WebElement item : menuItems) {

            if (item.getText().trim()
                    .equalsIgnoreCase(optionName)) {

                System.out.println(
                    "Clicking the " + optionName
                );

                item.click();

                found = true;

                break;
            }
        }

        if (!found) {

            throw new RuntimeException(
                "Profile menu option not found: " + optionName
            );
        }
    }
}
