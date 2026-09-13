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

public class LocatorExample {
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
    
    @Test(priority = 1)
    public void locateById() throws InterruptedException {
        ElementHandle element = page.querySelector("#name");
        element.fill("Nusrat");
        Thread.sleep(5000);
    }
        
    @Test(priority = 2)
    public void locateByName() throws InterruptedException {
        ElementHandle element = page.querySelector("[name = mobile]");
        element.fill("01878798098");
        Thread.sleep(5000);
    }

    @Test(priority = 3)
    public void locateByXpath() throws InterruptedException {
        ElementHandle element = page.querySelector("//input[@id='subjects']");
 element.fill("Science");
        Thread.sleep(5000);
    }
    
    @Test(priority = 4)
    public void locateByXpath_Contains() throws InterruptedException {
        // Using a known input field with contains()
        ElementHandle element = page.querySelector("//input[contains(@id, 'email')]");
        element.fill("test@gmail.com");
        Thread.sleep(3000);
    }
    
    @Test(priority = 5)
    public void locateByTagName() throws InterruptedException {
        // Using a known input field with contains()
      List<ElementHandle> elements = page.querySelectorAll("a");
        int count = elements.size();
        System.out.println("Number of element using a Tag :" +count);
        Thread.sleep(3000);
        for(ElementHandle element:elements) {
        	String href = element.getAttribute("href");
        
        	System.out.println("Link"+href);
        }
        Thread.sleep(3000);

        
    }
    @AfterSuite
    public void closeBrowser() {
        page.close();
        browser.close();
        playwright.close();
    }
}