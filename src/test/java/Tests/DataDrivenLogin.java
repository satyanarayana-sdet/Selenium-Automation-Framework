
package Tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.MediaEntityBuilder;

import Base.Base;
import Pages.Login_Page;
import Utils.ExcelUtils;
import Utils.ExtentManager;
import Utils.ExtentTestManager;
import Utils.Screenshot;

public class DataDrivenLogin extends Base {

	Login_Page loginpage;
	Screenshot sh;

	// Browser initialization and ExtentTest initialization

	@BeforeMethod
	public void strBrows() {

		loginpage = new Login_Page(driver);

		ExtentTestManager.setTest(ExtentManager.getInstance().createTest("Data Driven Login Test"));
	}

	// DataProvider for Excel data

	@DataProvider(name = "loginData")
	public Object[][] getLoginData() {

		String path = System.getProperty("user.dir") + "/src/test/resources/TestData.xlsx";

		return ExcelUtils.getExcelData(path, "LoginData");
	}

	// Data-driven login test

	@Test(dataProvider = "loginData")
	public void loginTest(String username, String password, String expected) throws InterruptedException, IOException {

		ExtentTestManager.getTest().info("Username: " + username);
		ExtentTestManager.getTest().info("Expected Result: " + expected);

		loginpage.login(username, password);

		String actualUrl = driver.getCurrentUrl();

		System.out.println("Expected Result: " + expected);
		System.out.println("Actual URL: " + actualUrl);

		if (expected.equalsIgnoreCase("Success")) {

			Assert.assertTrue(actualUrl.contains("dashboard/index"), "Login should be successful");

			sh = new Screenshot(driver);
			sh.tascrn("login_success");

			ExtentTestManager.getTest().pass("Login successful");

		} else if (expected.equalsIgnoreCase("Failure")) {

			Assert.assertFalse(actualUrl.contains("dashboard/index"), "Login should fail for invalid credentials");

			ExtentTestManager.getTest().pass("Login failed as expected");

		} else {

			Assert.fail("Invalid expected result in Excel: " + expected);
		}
	}

	// Capture screenshot when test fails

	@AfterMethod
	public void captureScreenshotOnFailure(ITestResult result) throws IOException, InterruptedException {

		if (result.getStatus() == ITestResult.FAILURE) {
			

			sh = new Screenshot(driver);

			String screenshotPath = sh.tascrn("login_failed_" + System.currentTimeMillis());

			ExtentTestManager.getTest().fail("Test Failed: " + result.getThrowable(),
					MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

		} else if (result.getStatus() == ITestResult.SKIP) {

			ExtentTestManager.getTest().skip("Test Skipped");

		}
		ExtentTestManager.unload();
	}



@AfterSuite
public void flushReport() {

    ExtentManager.getInstance().flush();
}}
