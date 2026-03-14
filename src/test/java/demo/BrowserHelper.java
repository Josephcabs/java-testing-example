package demo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class BrowserHelper {
    public static final String GOOGLE_URL = "https://www.google.com";

    private BrowserHelper() {
    }

    public static WebDriver openGooglePage() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1280,800");

        WebDriver driver = new ChromeDriver(options);
        driver.get(GOOGLE_URL);
        return driver;
    }

    public static String openGoogleAndGetTitle() {
        WebDriver driver = openGooglePage();
        try {
            return driver.getTitle();
        } finally {
            driver.quit();
        }
    }
}
