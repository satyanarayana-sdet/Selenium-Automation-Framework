
package Pages;

import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.Screenshot;
import Utils.WaitUtils;

public class Admin {

    private WebDriver driver;

    private WaitUtils waitutils;

    private Screenshot sh;

    public Admin(WebDriver driver) {

        this.driver = driver;

        waitutils = new WaitUtils(driver);

        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "button[title='Help']")
    WebElement help;

    public void helpclick() throws IOException {

        String parentWindow = driver.getWindowHandle();

        waitutils.waitforClickable(help);

        help.click();

        Set<String> allwindows = driver.getWindowHandles();

        for (String window : allwindows) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);

                sh = new Screenshot(driver);

                sh.tascrn("help");

                break;
            }
        }

        String currenttitle = driver.getTitle();

        System.out.println(currenttitle);

        driver.close();

        driver.switchTo().window(parentWindow);
    }
}
