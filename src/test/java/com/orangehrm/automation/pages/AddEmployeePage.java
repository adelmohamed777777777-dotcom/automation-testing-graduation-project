package com.orangehrm.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddEmployeePage extends BasePage {

    private final By addEmployeeTab = By.xpath("//nav[@aria-label='Topbar Menu']//a[normalize-space()='Add Employee']");
    private final By firstNameInput = By.name("firstName");
    private final By lastNameInput = By.name("lastName");
    private final By saveButton = By.cssSelector("button[type='submit']");
    private final By firstNameError = By.xpath(
            "//input[@name='firstName']/ancestor::div[contains(@class,'oxd-input-group')][1]"
                    + "//span[contains(@class,'oxd-input-field-error-message')]");
    private final By personalDetailsHeader = By.xpath("//h6[normalize-space()='Personal Details']");

    public AddEmployeePage(WebDriver driver) {
        super(driver);
    }

    @Step("Click 'Add Employee' in the PIM menu")
    public void openFromPimMenu() {
        click(addEmployeeTab);
    }

    @Step("Check the URL contains /pim/addEmployee")
    public boolean isAddEmployeeUrl() {
        return urlContains("/pim/addEmployee");
    }

    @Step("Check the First Name field is displayed")
    public boolean isFirstNameDisplayed() {
        return isDisplayed(firstNameInput);
    }

    @Step("Check the Last Name field is displayed")
    public boolean isLastNameDisplayed() {
        return isDisplayed(lastNameInput);
    }

    @Step("Enter first name '{0}'")
    public void enterFirstName(String firstName) {
        type(firstNameInput, firstName);
    }

    @Step("Enter last name '{0}'")
    public void enterLastName(String lastName) {
        type(lastNameInput, lastName);
    }

    @Step("Click Save")
    public void clickSave() {
        click(saveButton);
    }

    @Step("Read the validation error under First Name")
    public String getFirstNameError() {
        return getText(firstNameError);
    }

    @Step("Check the Personal Details page opened for the new employee")
    public boolean isPersonalDetailsPageOpen() {
        return urlContains("/pim/viewPersonalDetails/empNumber/") && isDisplayed(personalDetailsHeader);
    }
}
