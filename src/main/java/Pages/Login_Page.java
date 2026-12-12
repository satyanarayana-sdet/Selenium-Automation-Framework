
package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.WaitUtils;

public class Login_Page {

    private WebDriver driver;
    private WaitUtils waitutils;
    private WebDriverWait wait;

    public Login_Page(WebDriver driver) {

        this.driver = driver;

        waitutils = new WaitUtils(driver);

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );

        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "username")
    WebElement usernametxt;

    @FindBy(name = "password")
    WebElement passwordtxt;

    @FindBy(css = "button[type='submit']")
    WebElement loginbtn;

    @FindBy(xpath = "//h6[text()='Dashboard']")
    WebElement dashboardHeading;

    // Login method

    public void login(String username, String password) {

        waitutils.waitForElement(usernametxt);

        usernametxt.clear();
        usernametxt.sendKeys(username);

        waitutils.waitForElement(passwordtxt);

        passwordtxt.clear();
        passwordtxt.sendKeys(password);

        waitutils.waitforClickable(loginbtn);

        loginbtn.click();

        // Wait for successful or unsuccessful login

        wait.until(ExpectedConditions.or(

            ExpectedConditions.visibilityOf(dashboardHeading),

            ExpectedConditions.visibilityOfElementLocated(
                By.xpath(
                    "//div[contains(@class,'oxd-alert-content')]"
                )
            )

        ));
    }
}
