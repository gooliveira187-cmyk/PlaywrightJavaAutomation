package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import base.BaseTest;


public class FirstTest extends BaseTest {
	
	@Test
	public void verifyTitle() {
		
		if(page.isVisible("button:has-text('Accept all')")) {
		 
			page.click("button:has-text('Accept all')");
		
		}
		System.out.println("Google NCR openeded successsfully..!");
		System.out.println("The Page Title is: " + page.title());

		
	}
	
	/*public static void main(String[] args) {
		
		try(Playwright playwright = Playwright.create()){
			
			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
				
			Page page = browser.newPage();
				
			page.navigate("https://www.msn.com/pt-br");
			
			System.out.println("The Page Title is: " + page.title());
			
			browser.close();
			
				}
			
		}*/
			
		
		
	}


