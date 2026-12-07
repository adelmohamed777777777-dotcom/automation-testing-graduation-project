package com.orangehrm.automation.tests;

import com.orangehrm.automation.base.BaseTest;
import com.orangehrm.automation.pages.AdminUsersPage;
import com.orangehrm.automation.pages.SidebarComponent;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Epic("OrangeHRM")
@Feature("Admin - User Management")
public class AdminUserTest extends BaseTest {

    @Test(description = "TC9 - Verify Admin > Add User page")
    @Severity(SeverityLevel.NORMAL)
    @Description("The Add User form has User Role, Employee Name, Username and Password fields.")
    public void verifyAddUserForm() {
        loginAsAdmin();
        new SidebarComponent(driver()).navigateTo("Admin");
        AdminUsersPage users = new AdminUsersPage(driver());
        Assert.assertTrue(users.isLoaded(), "Admin > Users page should be open");

        users.clickAdd();
        Assert.assertTrue(users.isAddUserPage(), "Add User page should be open");

        SoftAssert soft = new SoftAssert();
        for (String field : new String[]{"User Role", "Employee Name", "Username", "Password"}) {
            soft.assertTrue(users.isFieldDisplayed(field), "'" + field + "' should be on the Add User form");
        }
        soft.assertAll();
    }
}
