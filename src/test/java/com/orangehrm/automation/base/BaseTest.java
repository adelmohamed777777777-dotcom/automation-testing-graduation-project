package com.orangehrm.automation.base;

import com.orangehrm.automation.pages.DashboardPage;
import com.orangehrm.automation.pages.LoginPage;
import com.orangehrm.automation.utils.ConfigReader;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.ByteArrayInputStream;

public abstract class BaseTest {

    protected final Logger log = LogManager.getLogger(getClass());

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initDriver();
        String loginUrl = ConfigReader.get("base.url") + "auth/login";
        log.info("Opening {}", loginUrl);
        driver().get(loginUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            log.error("Test '{}' FAILED: {}", result.getName(), result.getThrowable() == null
                    ? "no details" : result.getThrowable().getMessage());
            attachScreenshot();
        }
        DriverManager.quitDriver();
    }

    protected WebDriver driver() {
        return DriverManager.getDriver();
    }

    /** Logs in with the credentials from config.properties and waits for the dashboard. */
    protected DashboardPage loginAsAdmin() {
        new LoginPage(driver()).login(ConfigReader.get("username"), ConfigReader.get("password"));
        DashboardPage dashboard = new DashboardPage(driver());
        dashboard.isHeaderDisplayed();
        return dashboard;
    }

    private void attachScreenshot() {
        try {
            byte[] png = ((TakesScreenshot) driver()).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Screenshot on failure", "image/png", new ByteArrayInputStream(png), ".png");
        } catch (Exception e) {
            log.warn("Could not take screenshot: {}", e.getMessage());
        }
    }
}
