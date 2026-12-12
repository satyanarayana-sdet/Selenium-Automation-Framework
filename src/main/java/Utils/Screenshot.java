
package Utils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class Screenshot {

    private WebDriver driver;

    public Screenshot(WebDriver driver) {
        this.driver = driver;
    }

    public String tascrn(String name) throws IOException {

        // Wait for page loading
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(webDriver ->
            ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState")
                .equals("complete")
        );

        // Screenshot folder
        File folder = new File(
            "C:\\KCSM12\\ORM_Testing\\screenshot"
        );

        if (!folder.exists()) {
            folder.mkdirs();
        }

        // Capture screenshot
        File src = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        String fileName = name + "_"
                + System.currentTimeMillis() + ".png";

        File dest = new File(folder, fileName);

        Files.copy(src, dest);

        System.out.println("Screenshot saved: "
                + dest.getAbsolutePath());

        return dest.getAbsolutePath();
    }
}
