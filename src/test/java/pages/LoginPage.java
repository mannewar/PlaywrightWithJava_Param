package pages;

import com.microsoft.playwright.Page;

public class LoginPage {

	private final String usernameTextbox = "input[name='username']";
	private final String passwordTextbox = "input[name='password']";
	private final String loginButton = "button[type='submit']";
	private Page page;

	public LoginPage(Page page) {
		this.page = page;
	}

	public void login(String username, String pswd) {
		page.fill(usernameTextbox, username);
		page.fill(passwordTextbox, pswd);
		page.click(loginButton);
	}

}
