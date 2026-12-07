package com.orangehrm.automation.tests;

import com.orangehrm.automation.base.BaseTest;
import com.orangehrm.automation.pages.EmployeeListPage;
import com.orangehrm.automation.pages.SidebarComponent;
import com.orangehrm.automation.utils.TestDataProviders;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

@Epic("OrangeHRM")
@Feature("PIM - Employee Search")
public class EmployeeSearchTest extends BaseTest {

    @Test(description = "TC4 - Search for an employee",
            dataProvider = "searchEmployee", dataProviderClass = TestDataProviders.class)
    @Severity(SeverityLevel.CRITICAL)
    @Description("Searching a known employee returns a row containing that name.")
    public void searchExistingEmployee(Map<String, String> data) {
        loginAsAdmin();
        new SidebarComponent(driver()).navigateTo("PIM");
        EmployeeListPage list = new EmployeeListPage(driver());
        Assert.assertTrue(list.isLoaded(), "Employee List page should be open");

        list.searchByName(data.get("name"));

        Assert.assertTrue(list.resultsContain(data.get("name")),
                "Results table should contain '" + data.get("name") + "'");
    }

    @Test(description = "TC5 - Search for a non-existing employee",
            dataProvider = "nonExistingEmployee", dataProviderClass = TestDataProviders.class)
    @Severity(SeverityLevel.NORMAL)
    @Description("Searching an unknown name shows 'No Records Found'.")
    public void searchNonExistingEmployee(Map<String, String> data) {
        loginAsAdmin();
        new SidebarComponent(driver()).navigateTo("PIM");
        EmployeeListPage list = new EmployeeListPage(driver());
        Assert.assertTrue(list.isLoaded(), "Employee List page should be open");

        list.searchByName(data.get("name"));

        Assert.assertTrue(list.isNoRecordsFoundDisplayed(), "'No Records Found' should be displayed");
    }
}
