package com.orangehrm.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.stream.Collectors;

public class EmployeeListPage extends BasePage {

    private final By employeeNameInput = By.xpath(
            "//label[normalize-space()='Employee Name']/ancestor::div[contains(@class,'oxd-input-group')][1]//input");
    private final By searchButton = By.xpath("//button[normalize-space()='Search']");
    private final By resultRows = By.cssSelector(".oxd-table-body .oxd-table-card");
    private final By noRecordsFound = By.xpath("//*[normalize-space(text())='No Records Found']");

    public EmployeeListPage(WebDriver driver) {
        super(driver);
    }

    @Step("Check the Employee List page is open")
    public boolean isLoaded() {
        return urlContains("/pim/viewEmployeeList");
    }

    @Step("Search for employee '{0}'")
    public void searchByName(String name) {
        log.info("Searching employee '{}'", name);
        type(employeeNameInput, name);
        click(searchButton);
    }

    /** Waits until the results table contains the given text (whitespace-normalised, case-insensitive). */
    @Step("Check the results table contains '{0}'")
    public boolean resultsContain(String text) {
        String expected = text.replaceAll("\\s+", " ").trim().toLowerCase();
        try {
            return wait.until(d -> {
                String all = d.findElements(resultRows).stream()
                        .map(WebElement::getText)
                        .collect(Collectors.joining(" "))
                        .replaceAll("\\s+", " ")
                        .toLowerCase();
                return all.contains(expected);
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Check the 'No Records Found' message is displayed")
    public boolean isNoRecordsFoundDisplayed() {
        return isDisplayed(noRecordsFound);
    }
}
