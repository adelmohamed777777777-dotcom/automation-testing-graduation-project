package com.orangehrm.automation.tests;

import com.orangehrm.automation.base.BaseTest;
import com.orangehrm.automation.pages.FooterComponent;
import com.orangehrm.automation.pages.SidebarComponent;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

@Epic("OrangeHRM")
@Feature("UI")
public class UiTest extends BaseTest {

    @Test(description = "TC10 - Verify the OrangeHRM footer/branding link")
    @Severity(SeverityLevel.MINOR)
    @Description("Footer shows 'OrangeHRM, Inc' and the link opens orangehrm.com in a new tab.")
    public void verifyFooterBrandingLink() {
        loginAsAdmin();
        FooterComponent footer = new FooterComponent(driver());

        Assert.assertTrue(footer.getFooterText().contains("OrangeHRM, Inc"),
                "Footer text should contain 'OrangeHRM, Inc'");

        footer.clickBrandingLinkAndSwitchToNewTab();
        Assert.assertTrue(footer.getNewTabUrl().contains("orangehrm.com"),
                "New tab URL should contain orangehrm.com");
    }

    @Test(description = "TC11 - Verify sidebar menu UI")
    @Severity(SeverityLevel.NORMAL)
    @Description("Sidebar contains all the expected main menu items.")
    public void verifySidebarMenu() {
        loginAsAdmin();
        List<String> expected = Arrays.asList("Admin", "PIM", "Leave", "Time", "Recruitment",
                "My Info", "Performance", "Dashboard", "Directory");

        List<String> actual = new SidebarComponent(driver()).getMenuItems();

        Assert.assertTrue(actual.containsAll(expected),
                "Sidebar should contain " + expected + " but was " + actual);
    }
}
