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

public class IFrameHandling {
	String url = "https://www.tutorialspoint.com/selenium/practice/frames.php";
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
	page.navigate("https://www.tutorialspoint.com/selenium/practice/frames.php", new Page.NavigateOptions().setTimeout(60000));
	Thread.sleep(5000);
	
}
@Test(priority = 1)
public void countIFrameNumber() throws InterruptedException {
    page.navigate("https://www.tutorialspoint.com/selenium/practice/frames.php");
    
    List<ElementHandle> iframes = page.querySelectorAll("iframe");
    System.out.println("Number of IFrame: " + iframes.size());
    
    Thread.sleep(5000);
}

@Test(priority = 2)
public void switchToFrame() throws InterruptedException {
    page.navigate("https://www.tutorialspoint.com/selenium/practice/nestedframes.php");
    
    // Switch to the frame by its name or ID as shown in the video
    page.frame("frame1");
    
    // Locate element inside the frame and print its content
    ElementHandle text = page.querySelector("//*[text()='Selenium - Automation Practice Form']");
    System.out.println("Text: " + text.textContent());
    
    
    Thread.sleep(5000);
}


@AfterSuite
public void closeBrowser() {
page.close();
browser.close();
playwright.close();

}

}
