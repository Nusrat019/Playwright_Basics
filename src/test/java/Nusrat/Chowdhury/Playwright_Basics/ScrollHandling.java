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

public class ScrollHandling {
	 String url = "https://www.automationexercise.com/";
	    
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
	        context = browser.newContext(new Browser.NewContextOptions());
	        page = browser.newPage();
	        System.out.println("Browser Version :" + browser.version());
	    }

	    @Test(priority = 0)
	    public void OpenURL() throws InterruptedException {
	        page.navigate(url);
	        System.out.println(page.title());
	        Thread.sleep(5000);
	    }
	    
	    @Test(priority = 1 )
	    public void ScrollDown() throws InterruptedException {
	       String script = "window.scrollTo(0,document.body.scrollHeight)";
	       page.evaluate(script);
	        Thread.sleep(5000);
	    }
	    
	    @Test(priority = 2 )
	    public void ScrollUp() throws InterruptedException {
	       String script = "window.scrollTo(0,0)";
	       page.evaluate(script);
	        Thread.sleep(5000);
	    }
	    @Test(priority = 3)
	    public void scrollToElement() throws InterruptedException {
	    	ElementHandle element = page.querySelector("//button[@id='subscribe']");
	    	element.scrollIntoViewIfNeeded();
	    	Thread.sleep(5000);
	    	
	    }
	    
	    
	    @AfterSuite
	    public void closeBrowser() {
	        page.close();
	        browser.close();
	        playwright.close();
	    }

}



