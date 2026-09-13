package Nusrat.Chowdhury.Playwright_Basics;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class DatePicker {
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
        context = browser.newContext();
        page = browser.newPage();
        System.out.println("Browser Version: " + browser.version());
    }

    @Test(priority = 0)
    public void OpenURL() throws InterruptedException {
        page.navigate("https://gozayaan.com/");
        System.out.println("Page Title: " + page.title());
        Thread.sleep(5000);
    }

    @Test(priority = 1)
    public void DateSelect() throws InterruptedException {
        // 1. Click the departure date box to open the calendar popup
        Locator departDateBox = page.locator("//div[contains(@class, 'box') and contains(@class, 'date') and contains(@class, 'depart')]");
        departDateBox.click();
        System.out.println("Departure date picker clicked.");
        Thread.sleep(3000);

        // 2. Since date 6 is disabled, inject JS to remove the 'disabled' class and click it
        page.evaluate("() => {" +
            "  const daySpans = document.querySelectorAll('span.day.disabled');" +
            "  for (let span of daySpans) {" +
            "    if (span.textContent.trim() === '6') {" +
            "      span.classList.remove('disabled');" +
            "      span.click();" +
            "      break;" +
            "    }" +
            "  }" +
            "}");
        
        System.out.println("Forced selection of date 6 executed.");
        Thread.sleep(5000);
    }

    @AfterSuite
    public void closeBrowser() {
        if (page != null) page.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
        System.out.println("Browser closed successfully.");
    }
}