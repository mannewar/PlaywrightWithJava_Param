package pages;

import com.microsoft.playwright.Page;

public class HomePage {
	
	private final String timelink = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[4]/a";
	private final  Page page  ;
	
	

	public HomePage(Page page) {
		this.page = page;
	}
	
	public void clickTimeLink() {
		page.locator(timelink).click();
	}
	
}
