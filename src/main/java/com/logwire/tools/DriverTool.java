package com.logwire.tools;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class DriverTool {

    public static WebDriver driver;

    public static WebDriver getDriver() throws MalformedURLException {
        if (driver == null) {
            setupDriver();
        }
        return driver;
    }

    public static void setupDriver() throws MalformedURLException {
        if (driver == null) {
            // driver = new ChromeDriver();
            String browser = System.getProperty("browser", "grid");
            // conver to lowercase
            browser = browser.toLowerCase();
            switch (browser) {
                case "grid":
                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.setCapability("browserVersion", "138.0");
                    chromeOptions.setCapability("platformName", "Linux");
                    // Showing a test name instead of the session id in the Grid UI
                    chromeOptions.setCapability("se:name", "My simple test2");

                    DesiredCapabilities capability = new DesiredCapabilities();
                    capability.setCapability(ChromeOptions.CAPABILITY, chromeOptions);
                    driver = new RemoteWebDriver(new URL("http://192.168.1.94:4444/wd/hub"), capability);
                    break;
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                case "chrome":
                    driver = new ChromeDriver();
                    break;
                case "edge":
                    driver = new RemoteWebDriver(null);
                    break;
                default:
                    driver = new RemoteWebDriver(null);
                    break;
            }
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        }
    }

    public static void closeDriver() {
        System.out.println("Closing the driver");
        if (driver != null) {
            driver.quit();
            driver = null;
        }
        System.out.println("Driver closed successfully");
    }
}
