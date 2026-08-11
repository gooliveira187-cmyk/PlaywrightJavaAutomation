package base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class BaseTest {
	
	
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;
	
	@BeforeMethod
	public void setUp(Method method) {
		
		extent = ExtentManager.getInstance();
		test = extent.createTest(method.getName());
		
		playwright = Playwright.create();
		browser = playwright.chromium().launch(
				new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		
		page = browser.newPage(); 
		
		
		
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) {
		if(result.getStatus() == ITestResult.FAILURE) {
			test.fail(result.getThrowable());
			
			String screenshotPath = ScreenshotUtil.takeScreenshot(page, result.getName());
			
			System.out.println("*** screenshotPath: "+ screenshotPath);
			String projectpath = System.getProperty("user.dir");

			String absoluteScreenshootPath = projectpath +"/"+screenshotPath;
			System.out.println("*** absoluteScreenshootPath: "+ absoluteScreenshootPath);
			
			test.addScreenCaptureFromPath(absoluteScreenshootPath, "screenshot");
			//test.addScreenCaptureFromBase64String(screenshotPath);
			
		} else if (result.getStatus() == ITestResult.SUCCESS) {
			System.out.println("Teste Passou");
		} else {
			System.out.println("Teste Ignorou");
		}
		
		extent.flush();
		
		if(browser != null)browser.close();
		if(playwright != null)browser.close();
	
		
	}

}
