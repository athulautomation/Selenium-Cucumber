package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverFactory {
    private static WebDriver driver;

    public static WebDriver getDriver() throws MalformedURLException {
        if (driver == null) {
            String gridUrl = System.getProperty("GRID_URL");
            if (gridUrl != null && !gridUrl.isEmpty()) {
                DesiredCapabilities caps = new DesiredCapabilities();
                caps.setBrowserName("chrome");
                driver = new RemoteWebDriver(new URL(gridUrl), caps);
            } else {
                driver = new ChromeDriver();
            }
            driver.manage().window().maximize();
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
