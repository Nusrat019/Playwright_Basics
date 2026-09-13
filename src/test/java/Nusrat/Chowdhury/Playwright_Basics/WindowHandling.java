package Nusrat.Chowdhury.Playwright_Basics;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class WindowHandling {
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
    public void switchToWindow() throws InterruptedException {
        // 1. Navigate to the first URL on the initial page
        page.navigate(url);
        System.out.println(page.title());
        Thread.sleep(3000);

        // 2. Open a new window/tab using the context
        Page secondWindow = browser.newContext().newPage();
        secondWindow.bringToFront();
        secondWindow.navigate("https://www.daraz.com.bd/");
        Thread.sleep(3000);

        // 3. Switch back focus to the original window
        page.bringToFront();
        Thread.sleep(3000);
    }

    @AfterSuite
    public void closeBrowser() {
        page.close();
        browser.close();
        playwright.close();
    }
}