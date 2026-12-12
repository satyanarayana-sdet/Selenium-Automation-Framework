
package Tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.Base;
import Pages.Dashboard;
import Pages.Login_Page;
import Pages.performance;
import Utils.ExtentManager;
import Utils.ExtentTestManager;
import Utils.Screenshot;

public class Login_PageTest extends Base {

    Login_Page loginpage;
    Dashboard dashboard;
    performance per;
    Screenshot sh;

    @BeforeMethod
    public void strBrows() {

        System.out.println("Executing: "
                + this.getClass().getName());

        ExtentTestManager.setTest(
            ExtentManager.getInstance()
                .createTest("Login Page Test")
        );

        loginpage = new Login_Page(driver);

        loginpage.login(
            config.getProperty("username"),
            config.getProperty("password")
        );
    }

    @Test
    public void login() throws IOException {

        sh = new Screenshot(driver);
        sh.tascrn("login");

        Assert.assertTrue(
            driver.getCurrentUrl().contains("dashboard/index")
        );

        ExtentTestManager.getTest().pass(
            "Login successful"
        );
    }

    @Test
    public void perform() throws IOException {

        dashboard = new Dashboard(driver);

        dashboard.search("Performance");

        ExtentTestManager.getTest().info(
            "Performance is selected"
        );

        per = new performance(driver);

        per.selectConfigureOption("Trackers");//Trackers

        ExtentTestManager.getTest().info(
            "Trackers option is selected"
        );

        sh = new Screenshot(driver);
        sh.tascrn("tracker");

        ExtentTestManager.getTest().pass(
            "Performance Tracker test completed"
        );
    }

    @org.testng.annotations.AfterMethod
    public void unloadExtentTest() {
        ExtentTestManager.unload();
    }
}
