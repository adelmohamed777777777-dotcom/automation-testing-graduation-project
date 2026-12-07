package com.orangehrm.automation.tests;

import com.orangehrm.automation.base.BaseTest;
import com.orangehrm.automation.pages.AddEmployeePage;
import com.orangehrm.automation.pages.EmployeeListPage;
import com.orangehrm.automation.pages.SidebarComponent;
import com.orangehrm.automation.utils.DataUtils;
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
@Feature("PIM - Add Employee")
public class AddEmployeeTest extends BaseTest {

    private AddEmployeePage openAddEmployeePage() {
        loginAsAdmin();
        new SidebarComponent(driver()).navigateTo("PIM");
        AddEmployeePage page = new AddEmployeePage(driver());
        page.openFromPimMenu();
        return page;
    }

    @Test(description = "TC6 - Open Add Employee page")
    @Severity(SeverityLevel.NORMAL)
    @Description("Add Employee page opens with First Name and Last Name fields.")
    public void openAddEmployeePageTest() {
        AddEmployeePage page = openAddEmployeePage();

        Assert.assertTrue(page.isAddEmployeeUrl(), "URL should contain /pim/addEmployee");
        Assert.assertTrue(page.isFirstNameDisplayed(), "First Name field should be displayed");
        Assert.assertTrue(page.isLastNameDisplayed(), "Last Name field should be displayed");
    }

    @Test(description = "TC7 - Add employee with empty required field",
            dataProvider = "emptyFirstName", dataProviderClass = TestDataProviders.class)
    @Severity(SeverityLevel.NORMAL)
    @Description("Saving without a First Name shows 'Required' under First Name.")
    public void addEmployeeWithEmptyFirstName(Map<String, String> data) {
        AddEmployeePage page = openAddEmployeePage();
        page.enterLastName(data.get("lastName"));
        page.clickSave();

        Assert.assertEquals(page.getFirstNameError(), "Required",
                "First Name should show the 'Required' validation error");
    }

    @Test(description = "TC8 - End-to-end: add a new employee successfully",
            dataProvider = "newEmployee", dataProviderClass = TestDataProviders.class)
    @Severity(SeverityLevel.BLOCKER)
    @Description("Create an employee, land on Personal Details, then find the employee in the list.")
    public void addEmployeeEndToEnd(Map<String, String> data) {
        String firstName = data.get("firstName");
        // random suffix keeps the name unique on the shared public demo site
        String lastName = data.get("lastName") + DataUtils.randomAlpha(5);

        AddEmployeePage page = openAddEmployeePage();
        page.enterFirstName(firstName);
        page.enterLastName(lastName);
        page.clickSave();

        Assert.assertTrue(page.isPersonalDetailsPageOpen(),
                "Personal Details page should open for the new employee");

        new SidebarComponent(driver()).navigateTo("PIM");
        EmployeeListPage list = new EmployeeListPage(driver());
        Assert.assertTrue(list.isLoaded(), "Employee List page should be open");
        list.searchByName(firstName + " " + lastName);

        Assert.assertTrue(list.resultsContain(firstName + " " + lastName),
                "New employee '" + firstName + " " + lastName + "' should appear in the results");
    }
}
