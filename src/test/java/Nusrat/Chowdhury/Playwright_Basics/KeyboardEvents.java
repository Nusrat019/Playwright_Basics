package Nusrat.Chowdhury.Playwright_Basics;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.ElementHandle;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class KeyboardEvents {
	String url = "https://www.tutorialspoint.com/selenium/practice/register.php";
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
@Test(priority=0)
public void OpenURL() throws InterruptedException {
	page.navigate(url);
	System.out.println(page.title());
	Thread.sleep(5000);
	
}
@Test(priority =1)
public void KeyboardTest() throws InterruptedException {
	ElementHandle firstName = page.querySelector("//input[@id='firstname']");
	firstName.click();
	page.keyboard().type("nusrat");
	Thread.sleep(5000);
	page.keyboard().down("Control");
	page.keyboard().press("KeyA");
	page.keyboard().up("Control");
	page.keyboard().down("Control");
	page.keyboard().press("KeyC");
	page.keyboard().up("Control");
	Thread.sleep(5000);
	page.keyboard().press("Tab");
	page.keyboard().down("Control");
	page.keyboard().press("KeyV");
	page.keyboard().up("Control");
	Thread.sleep(5000);
}
@AfterSuite
public void closeBrowser() {
page.close();
browser.close();
playwright.close();

}
}



