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

public class CheckBoxHandling {
	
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
	  /*  @Test(priority = 1)
	    public void checkchecked() throws InterruptedException {
	    	ElementHandle element = page.querySelector("//div[7]//div[1]//div[1]//div[2]//input[1]");
	    	element.click();
	    	Thread.sleep(5000);
	    }*/
	    @Test
	    public void checkchecked() throws InterruptedException {
	    	List<ElementHandle> elements = page.querySelectorAll("//input[@type='checkbox']");
	    	for(ElementHandle element:elements) {
	    		
	    		if(!element.isChecked()) {
	    			element.click();
	    		}
	    		Thread.sleep(5000);
	    	}
	    }
	    
	    @AfterSuite
	    public void closeBrowser() {
	        page.close();
	        browser.close();
	        playwright.close();
	    }
	    

}
