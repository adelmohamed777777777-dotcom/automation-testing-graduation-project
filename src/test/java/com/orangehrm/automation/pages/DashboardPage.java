package com.orangehrm.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    private final By header = By.xpath("//h6[normalize-space()='Dashboard']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    @Step("Check the URL contains /dashboard/index")
    public boolean isDashboardUrl() {
        return urlContains("/dashboard/index");
    }

    @Step("Check the 'Dashboard' header is displayed")
    public boolean isHeaderDisplayed() {
        return isDisplayed(header);
    }
}
