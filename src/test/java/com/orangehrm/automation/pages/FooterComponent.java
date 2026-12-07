package com.orangehrm.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FooterComponent extends BasePage {

    private final By footer = By.cssSelector("p.orangehrm-copyright");
    private final By brandingLink = By.xpath(
            "//p[contains(@class,'orangehrm-copyright')]//a[normalize-space()='OrangeHRM, Inc']");

    public FooterComponent(WebDriver driver) {
        super(driver);
    }

    @Step("Scroll to the footer and read its text")
    public String getFooterText() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", waitVisible(footer));
        return getText(footer);
    }

    @Step("Click the 'OrangeHRM, Inc' link and switch to the new tab")
    public void clickBrandingLinkAndSwitchToNewTab() {
        String parent = driver.getWindowHandle();
        click(brandingLink);
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(parent)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

    @Step("Read the URL of the new tab")
    public String getNewTabUrl() {
        wait.until(ExpectedConditions.urlContains("orangehrm.com"));
        return driver.getCurrentUrl();
    }
}
