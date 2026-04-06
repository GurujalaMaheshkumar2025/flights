package requirements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    private static WebDriver driver; // ✅ Static so it's accessible everywhere
    static ConfigurationFiles config;

//    public DriverFactory() throws Exception { // ✅ Removed WebDriver parameter
//        config = new ConfigurationFiles();
//        this.driver=driver;
//    }

    public static WebDriver openBrowser() throws Exception  {
    	config = new ConfigurationFiles();
        if (config.getbrowser().equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (config.getbrowser().equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        driver.manage().window().maximize();
        driver.navigate().to(config.geturl());
        return driver;
    }

//    public static WebDriver getDriver() { // ✅ Static getter
//        return driver;
//    }

    public static void closeBrowser() {
        if (driver != null) {
            driver.close();
        }
    }

    public void quitBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null; // ✅ Reset after quit
        }
    }
}