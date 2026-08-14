package tests;

import org.testng.annotations.Test;

import base.Basetest;

public class FirstTest extends Basetest {

	@Test
	public void verifyTitle() {
		page.navigate("https://www.google.com/");
		// handle cookies popus
		if (page.isVisible("button:has-text('Accept all')")) {
			page.click("button:has-text('Accept all')");
		}
		System.out.println("The page Title is " + page.title());

	}

	/*
	 * public static void main(String[] args) {
	 * 
	 * try (Playwright playwright = Playwright.create()) { Browser browser =
	 * playwright.chromium().launch(new
	 * BrowserType.LaunchOptions().setHeadless(false));
	 * 
	 * Page page = browser.newPage();
	 * 
	 * page.navigate("https://mvnrepository.com/");
	 * 
	 * System.out.println("The page Title is " + page.title());
	 * 
	 * browser.close(); } }
	 */

}
