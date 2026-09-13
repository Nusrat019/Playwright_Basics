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

import junit.framework.Assert;

public class AlertHandling {
	String url = "https://www.tutorialspoint.com/selenium/practice/alerts.php";
    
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
 public void AcceptAlert() throws InterruptedException {
	 page.onceDialog(Dialog ->{
		 System.out.println("Dialog Message " + Dialog.message());
		 System.out.println("Dialog Type "+ Dialog.type());
Dialog.accept();
			 
			 
	 });
	 Locator alertButton = page.locator("button[onclick='myDesk()']");
	// Or using an XPath targeting the button:
	// Locator alertButton = page.locator("//button[text()='Alert']");
	 alertButton.click();
	 
	 Thread.sleep(5000);
 }
 @Test(priority = 2)
 public void CancelAlert() throws InterruptedException {
     // 1. Listen for the dialog and dismiss (cancel) it
     page.onceDialog(dialog -> {
         System.out.println("Dialog Message: " + dialog.message());
         System.out.println("Dialog Type: " + dialog.type());
         dialog.dismiss(); // Clicks 'Cancel' on the confirm box
     });
     
     // 2. Locate the button and click it to trigger the dialog
     Locator alertButton = page.locator("button[onclick='myDesk()']");
     alertButton.click(); // Use .click(), NOT dismiss()
     
     Thread.sleep(5000);
 }
 
 @Test(priority = 3)
 public void manageAlert() throws InterruptedException {
     // Define your condition here (e.g., "accept" or "reject")
     String condition = "accept"; 
     
     page.onceDialog(dialog -> {
         System.out.println("Dialog Message: " + dialog.message());
         System.out.println("Dialog Type: " + dialog.type());
         
         if (dialog.type().equals("alert")) {
             dialog.accept();
         } else if (dialog.type().equals("confirm")) {
             if (condition.equals("accept")) {
                 dialog.accept();
             } else if (condition.equals("reject")) {
                 dialog.dismiss();
             }
         } else if (dialog.type().equals("prompt")) {
             if (condition.equals("accept")) {
                 dialog.accept("Hello Alert");
             } else if (condition.equals("reject")) {
                 dialog.dismiss();
             }
         }
     });
     
     // Locate and click the button to trigger the dialog
     Locator alertButton = page.locator("button[onclick='myDesk()']");
     alertButton.click();
     
     Thread.sleep(5000);
 }

    
    
    @AfterSuite
    public void closeBrowser() {
        page.close();
        browser.close();
        playwright.close();
    }


}
