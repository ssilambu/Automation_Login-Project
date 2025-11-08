package tests;



import Base.BrowserFactory;
import pages.LoginPage;
import search.SearchPage;
import org.openqa.selenium.WebDriver;

public class LinkedInSearchTest {

    public static void main(String[] args) {
        WebDriver driver = BrowserFactory.startBrowser();

        try {
            LoginPage login = new LoginPage(driver);
            login.login(" silambarasans7022@gmail.com", "Silambu@86");

            SearchPage search = new SearchPage(driver);
            search.searchAndExport("Automation Tester India");

            System.out.println("=== LinkedIn Search Automation Completed ===");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
