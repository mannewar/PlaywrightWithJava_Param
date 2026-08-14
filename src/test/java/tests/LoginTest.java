package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.Basetest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends Basetest {

	@Test
	public void test() {
		LoginPage loginPage = new LoginPage(page);
		HomePage homePage = new HomePage(page);

		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		test.info("Enter Username  and password");
		loginPage.login("Admin", "admin123");
		homePage.clickTimeLink();
	}
	
	@Test
	public void test2() {
	
		test.skip("Skipping the test");
		throw new SkipException("Skipping this test");
	}
	
	@Test
	public void test3() {
		LoginPage loginPage = new LoginPage(page);
		HomePage homePage = new HomePage(page);

		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		test.info("Enter Username  and password");
		//loginPage.login("Admin", "admin123");
		homePage.clickTimeLink();
	}

}
