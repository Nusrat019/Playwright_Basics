package Nusrat.Chowdhury.Playwright_Basics;

import java.text.NumberFormat;
import java.text.ParseException;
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

public class WebTableHandling {
String url = "https://demo.guru99.com/test/web-table-element.php";
    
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
    public void fetchHading() throws InterruptedException {
        // Navigate to the Web Table practice page
        page.navigate("https://demo.guru99.com/test/web-table-element.php");
        
        // Option 1: Using a for-each loop with querySelectorAll
        List<ElementHandle> heading = page.querySelectorAll("//table[@class='dataTable']/thead/tr/th");
        for (ElementHandle value : heading) {
            String cellValue = value.textContent();
            System.out.print(" " + cellValue + " ");
        }
        System.out.println(); // New line for separation

        // Option 2: Using a standard for-loop with index lookup
        for (int i = 1; i <= heading.size(); i++) {
            ElementHandle headingValue = page.querySelector("//table[@class='dataTable']/thead/tr/th[" + i + "]");
            System.out.print(headingValue.textContent() + " ");
        }
        
        Thread.sleep(3000);
    }
    @Test(priority = 1)
    public void maxCurrentPrice() throws ParseException {
        String max;
        double m = 0, r = 0;
        
        List<ElementHandle> rows = page.querySelectorAll("//table[@class='dataTable']/tbody/tr");
        for (int i = 1; i <= rows.size(); i++) {
            // Get the text from the 4th column (Current Price)
            max = page.locator("//table[@class='dataTable']/tbody/tr[" + i + "]/td[4]").innerText();
            System.out.println(max);
            
            // Parse the string price into a Number
            NumberFormat f = NumberFormat.getNumberInstance();
            Number num = f.parse(max);
            
            // Convert to double to compare and find the maximum value
            max = num.toString();
            m = Double.parseDouble(max);
            if (m > r) {
                r = m;
            }
        }
        System.out.println("Max Price: " + r);
    }
    
    @Test(priority = 1)
    public void companyNameCheck() throws ParseException {
        String name;
        boolean flag = false;
        String expectedName = "Apollo Hospitals"; // You can change this to any company name you want to verify
        
        List<ElementHandle> rows = page.querySelectorAll("//table[@class='dataTable']/tbody/tr");
        for (int i = 1; i <= rows.size(); i++) {
            name = page.locator("//table[@class='dataTable']/tbody/tr[" + i + "]/td[1]").innerText();
            System.out.println(name);
            
            if (name.equals(expectedName)) {
                flag = true;
                break; // Found the company, exit loop if desired
            }
        }
        
        if (flag) {
            System.out.println("Company found: " + expectedName);
        } else {
            System.out.println("Company not found.");
        }
    }

}
