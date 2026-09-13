package Nusrat.Chowdhury.Playwright_Basics;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeSuite;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BrowserInit {
	Playwright playwright;
	BrowserType browserType;
	BrowserContext context;
	Browser browser;
	Page page;
	@BeforeSuite
	public void startBrowser() {
		playwright = Playwright.create();
		browserType = playwright.chromium();
		browser = browserType.launch(new BrowserType.LaunchOptions().setHeadless(false));
		context = browser.newContext(new Browser.NewContextOptions() );
		page = browser.newPage();
		System.out.println("Browser Version :" +browser.version());
		
	}
@Test
public void OpenURL() throws InterruptedException {
	page.navigate("https://gozayaan.com/");
	System.out.println(page.title());
	Thread.sleep(5000);
	
}
@AfterSuite
public void closeBrowser() {
page.close();
browser.close();
playwright.close();

}
}
