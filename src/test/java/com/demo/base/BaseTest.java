package com.demo.base;

import java.nio.file.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class BaseTest {
    protected WebDriver driver;
    protected final String baseUrl =
            System.getProperty("baseUrl", "https://the-internet.herokuapp.com");

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1366,768");
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        }
        driver = new ChromeDriver(options); // Selenium Manager fetches the driver
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) throws Exception {
        if (driver == null) return;
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                Path dir = Files.createDirectories(Path.of("target", "screenshots"));
                Files.write(dir.resolve(result.getName() + "-" + System.currentTimeMillis() + ".png"),
                        ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
            }
        } finally {
            driver.quit();
        }
    }
}
