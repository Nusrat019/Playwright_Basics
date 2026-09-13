package Nusrat.Chowdhury.Playwright_Basics;

import java.util.List;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.ElementHandle;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.SelectOption;

public class DropDownHandling {
	
	 String url = "https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php";
	    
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
	    @Test(priority=1)
public void selectByIndex() throws InterruptedException {
	ElementHandle element = page.querySelector("#state");
	element.selectOption(new SelectOption().setIndex(1));
	Thread.sleep(5000);
}
	   @Test(priority=2)  
	   public void selectByValue() throws InterruptedException {
		   
		   ElementHandle element = page.querySelector("#state");
		   element.selectOption(new SelectOption().setValue("NCR"));
		   Thread.sleep(5000);
		   
	   }
	   
	   @Test(priority=3)  
	   public void selectByVisibleText() throws InterruptedException {
		   
		   ElementHandle element = page.querySelector("#state");
		   element.selectOption(new SelectOption().setLabel("Rajasthan"));
		   Thread.sleep(5000);
		   
	   }
	   
	

	    
	    @AfterSuite
	    public void closeBrowser() {
	        page.close();
	        browser.close();
	        playwright.close();
	    }
	}


