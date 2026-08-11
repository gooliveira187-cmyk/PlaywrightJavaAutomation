package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import static org.testng.Assert.assertTrue;




public class LoginPage {

	private Page page;
	private final String usernameTextbox = "input[name='username']";
	private final String passwordTextbox = "input[name='password']";
	private final String loginButton = "button[type='submit']";
	private Locator invalidCredentials;
	
	
	public LoginPage(Page page) {
		this.page = page;
		invalidCredentials = page.getByText("Invalid credentials");
	}
	
	public void addUserName(String username) {
		page.fill(usernameTextbox, username);
	}
	
	public void addPassword(String password) {
		page.fill(passwordTextbox, password);
	}
	
	public void clickLoginButton() {
		page.click(loginButton);
	}
	
	public void errorInvalidCredential() {
		 assertTrue(
			        invalidCredentials.isVisible(),
			        "Mensagem de credenciais inválidas não foi exibida."
			    );
	}
	
	
	
	
	

}
