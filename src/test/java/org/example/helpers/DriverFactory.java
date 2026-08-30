package org.example.helpers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {
    private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver != null) return driver;

        String browser = System.getProperty("browser", "chrome").toLowerCase();

        ChromeOptions options = new ChromeOptions();

        switch (browser) {
            case "yandex":
                options.setBinary("/Applications/Yandex.app/Contents/MacOS/Yandex");
                break;
            case "chrome":
                break;
            default:
                throw new IllegalArgumentException("Поддерживаемые браузеры: chrome, yandex. Передано: " + browser);
        }

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
