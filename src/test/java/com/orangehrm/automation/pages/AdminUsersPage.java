package com.orangehrm.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminUsersPage extends BasePage {

    private final By addButton = By.xpath("//button[normalize-space()='Add']");

    public AdminUsersPage(WebDriver driver) {
        super(driver);
    }

    @Step("Check the Admin > User Management > Users page is open")
    public boolean isLoaded() {
        return urlContains("/admin/viewSystemUsers");
    }

    @Step("Click 'Add'")
    public void clickAdd() {
        click(addButton);
    }

    @Step("Check the Add User page is open")
    public boolean isAddUserPage() {
        return urlContains("/admin/saveSystemUser");
    }

    @Step("Check the '{0}' field is on the Add User form")
    public boolean isFieldDisplayed(String label) {
        return isDisplayed(By.xpath("//label[normalize-space()='" + label + "']"));
    }
}
