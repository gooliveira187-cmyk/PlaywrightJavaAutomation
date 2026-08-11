package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class HomePage {
	
	private final Page page;
	//private final String timeLink = "getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("\Time\"))";
	private final String timeLink = "oxd-icon oxd-main-menu-item--icon";
	private final String AdminButton = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a";
	private final String profileButton = "//img[@src='/web/index.php/pim/viewPhoto/empNumber/7']";
	private final String menuProfile = "oxd-dropdown-menu";
	private final String logoutButton = "//a[contains(@href, '/web/index.php/auth/logout')]";
	
	public HomePage(Page page) {
		this.page = page;
	}
	
	public void clickTimeLink() {
	    //page.click(timeLink);
		page.locator(timeLink);
	}
	
	
	
	public void clickAdminButton() {
		page.click(AdminButton);
	}
	
	public void buttonProfilePic() {
		page.click(profileButton);
	}
	
	public void menuProfileOptions() {
		page.locator(menuProfile);
	}
	
	public void buttonLogout() {
		page.click(logoutButton);
	}
	

}
