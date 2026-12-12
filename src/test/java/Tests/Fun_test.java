package Tests;

import org.testng.Assert;

import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Test;

import Base.Base;
import Pages.Dashboard;
import Pages.Login_Page;
import Utils.Screenshot;

public class Fun_test extends Base {
	Login_Page loginpage;
	Dashboard dashboard;
	Screenshot sh;

	@BeforeMethod
	public void strBrow() {

		
		loginpage = new Login_Page(driver);
		loginpage.login(config.getProperty("username"), config.getProperty("password"));
	}

	@Test
	public void ins_ans() {
		dashboard = new Dashboard(driver);

		if (driver.getCurrentUrl().contains("dashboard/index")) {
			System.out.println("it is in dashboard page");
			dashboard.clickProfileMenuOption("About");

			dashboard.clickProfileMenuOption("Support");

			dashboard.clickProfileMenuOption("Change Password");
			dashboard.clickProfileMenuOption("Logout");

		} else {
			System.out.println("it is in the wrong page");
		}

	}

}
