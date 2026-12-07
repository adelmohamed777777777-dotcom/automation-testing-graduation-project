package com.orangehrm.automation.tests;

import com.orangehrm.automation.base.BaseTest;
import com.orangehrm.automation.pages.DashboardPage;
import com.orangehrm.automation.pages.LoginPage;
import com.orangehrm.automation.utils.TestDataProviders;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

@Epic("OrangeHRM")
@Feature("Login")
public class LoginTest extends BaseTest {

    @Test(description = "TC1 - Login with valid credentials",
            dataProvider = "validLogin", dataProviderClass = TestDataProviders.class)
    @Severity(SeverityLevel.BLOCKER)
    @Description("A valid user lands on the dashboard.")
    public void validLogin(Map<String, String> data) {
        new LoginPage(driver()).login(data.get("username"), data.get("password"));
        DashboardPage dashboard = new DashboardPage(driver());

        Assert.assertTrue(dashboard.isDashboardUrl(), "URL should contain /dashboard/index");
        Assert.assertTrue(dashboard.isHeaderDisplayed(), "'Dashboard' header should be displayed");
    }

    @Test(description = "TC2 - Login with invalid credentials",
            dataProvider = "invalidLogin", dataProviderClass = TestDataProviders.class)
    @Severity(SeverityLevel.CRITICAL)
    @Description("Wrong credentials show 'Invalid credentials'.")
    public void invalidLogin(Map<String, String> data) {
        LoginPage login = new LoginPage(driver());
        login.login(data.get("username"), data.get("password"));

        Assert.assertEquals(login.getErrorMessage(), "Invalid credentials",
                "Error message should be 'Invalid credentials'");
    }

    @Test(description = "TC3 - Login with empty fields")
    @Severity(SeverityLevel.NORMAL)
    @Description("Empty username and password show 'Required' under both fields.")
    public void emptyFieldsLogin() {
        LoginPage login = new LoginPage(driver());
        login.clickLogin();

        List<String> messages = login.getRequiredMessages();
        Assert.assertEquals(messages.size(), 2, "Both fields should show a validation message");
        Assert.assertTrue(messages.stream().allMatch(m -> m.equals("Required")),
                "Both messages should read 'Required' but were " + messages);
    }
}
