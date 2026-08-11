package tests;

import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.*;

import base.BaseTest;

import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.*;


public class LoginTest extends BaseTest {

	
	@Test
	public void test() {

	    page.navigate(
	        "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
	    );

	    Locator username = page.getByRole(
	        AriaRole.TEXTBOX,
	        new Page.GetByRoleOptions().setName("Username")
	    );

	    Locator password = page.getByRole(
	        AriaRole.TEXTBOX,
	        new Page.GetByRoleOptions().setName("Password")
	    );

	    Locator loginButton = page.getByRole(
	        AriaRole.BUTTON,
	        new Page.GetByRoleOptions().setName("Login")
	    );

	    username.fill("Admin");
	    password.fill("admin123");

	    assertThat(loginButton).isVisible();
	    assertThat(loginButton).isEnabled();

	    loginButton.click();

	    assertThat(page).hasURL(
	        "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index"
	    );

	    page.getByRole(
	        AriaRole.LINK,
	        new Page.GetByRoleOptions().setName("Time")
	    ).click();
	}

}
