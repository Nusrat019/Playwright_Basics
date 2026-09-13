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

public class RetrieveData {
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
public void retrieveValues() throws InterruptedException {
	ElementHandle firstName = page.querySelector("//input[@id='firstname']");
	String attributeValue = firstName.getAttribute("placeholder");
	System.out.println(attributeValue);
	Thread.sleep(5000);
	}
@Test(priority =2)
public void retrieveTextValues() throws InterruptedException {
	

	System.out.println("URL :"+ page.url());
	Thread.sleep(5000);
	}
@Test(priority =3)
public void retrieveURL() throws InterruptedException {
	ElementHandle text = page.querySelector("//h1[normalize-space()='Selenium - Automation Practice Form']");

	System.out.println("Text Content"+text.textContent());
	Thread.sleep(5000);
	}

@AfterSuite
public void closeBrowser() {
page.close();
browser.close();
playwright.close();

}

}
