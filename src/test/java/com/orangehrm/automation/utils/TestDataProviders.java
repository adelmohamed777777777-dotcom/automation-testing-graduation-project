package com.orangehrm.automation.utils;

import org.testng.annotations.DataProvider;

public class TestDataProviders {

    @DataProvider(name = "validLogin")
    public Object[][] validLogin() {
        return JsonReader.getData("validLogin");
    }

    @DataProvider(name = "invalidLogin")
    public Object[][] invalidLogin() {
        return JsonReader.getData("invalidLogin");
    }

    @DataProvider(name = "searchEmployee")
    public Object[][] searchEmployee() {
        return JsonReader.getData("searchEmployee");
    }

    @DataProvider(name = "nonExistingEmployee")
    public Object[][] nonExistingEmployee() {
        return JsonReader.getData("nonExistingEmployee");
    }

    @DataProvider(name = "emptyFirstName")
    public Object[][] emptyFirstName() {
        return JsonReader.getData("emptyFirstName");
    }

    @DataProvider(name = "newEmployee")
    public Object[][] newEmployee() {
        return JsonReader.getData("newEmployee");
    }
}
