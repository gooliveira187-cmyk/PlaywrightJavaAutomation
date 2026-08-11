package pages;

import static org.testng.Assert.assertTrue;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AdminPage {
	
	private final Page page;
	private final String systemUser = "oxd-table-filter-header-title";
	private final String usernameAdminTextBox = "(//input[contains(@class, \"oxd-input\")])[2]";
	private final String searchButton = "button[type='submit']";
	private final String userFound = "oxd-table-decorator-card";
	private final String addUserButton = "(//button[@type='button'])[6]";
	private Locator titleAdminUser;
	private final String saveUserButton = "(//button[@type='submit'])[1]";
	private Locator errorMsgRequired;
	
	public AdminPage(Page page) {
		this.page = page;
		titleAdminUser = page.getByText("Add User");
		 errorMsgRequired = page.locator(
			        "span.oxd-input-field-error-message"
			    );
	}
	
	public void iconSystemUser() {
		page.locator(systemUser);
	}
	
	public void addAdminUserName(String useradmin) {
		page.fill(usernameAdminTextBox, useradmin);
	}
	
	public void clickSearchButton() {
		page.click(searchButton);
	}
	
	public void recordFound() {
		page.locator(userFound);
	}
	
	public void clickAddUserBtn() {
		page.click(addUserButton);
	}
	
	public void screenAddUser() {
		assertTrue(
		        titleAdminUser.isVisible(),
		        "Tela para adicionar usuário não está visível."
		    );
	}
	
	public void clickSaveUserBtn() {
		page.click(saveUserButton);
	}
	
	public void msgRequiredTextBox(){
		assertThat(errorMsgRequired)
        .hasCount(6);
	}

}
