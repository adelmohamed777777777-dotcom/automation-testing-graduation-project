package com.orangehrm.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class SidebarComponent extends BasePage {

    private final By menuItemNames = By.cssSelector(".oxd-main-menu-item .oxd-main-menu-item--name");

    public SidebarComponent(WebDriver driver) {
        super(driver);
    }

    @Step("Open the '{0}' menu from the sidebar")
    public void navigateTo(String menuName) {
        log.info("Navigating to sidebar menu '{}'", menuName);
        click(By.xpath("//a[contains(@class,'oxd-main-menu-item')][normalize-space()='" + menuName + "']"));
    }

    @Step("Read all sidebar menu items")
    public List<String> getMenuItems() {
        return getTexts(menuItemNames);
    }
}
