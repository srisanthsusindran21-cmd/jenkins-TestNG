package com.Test;

import org.testng.annotations.Test;
import com.Utilities.DPExcel;
import com.pages.Loginpage;

public class LoginTest extends BaseTest {
    // Verify Login Page Title
    @Test(description = "Verify Login Page Title")
    public void verifyLoginPage() {
        Loginpage objLogin = new Loginpage(getDriver());
        objLogin.verifyLoginPageTitle();
    }

    // Data Driven + Parallel Login Test
    @Test(dataProvider = "excelData", dataProviderClass = DPExcel.class, description = "Login Test with multiple credentials from Excel")
    public void loginTest(String username, String password) {
        Loginpage objLogin = new Loginpage(getDriver());

        // Perform login
        objLogin.login(username, password);

        // Smart validation (handles both cases)
        if (username.equalsIgnoreCase("Admin")) {
            objLogin.verifyDashboard();
        } else {
            objLogin.verifyErrorMessage();
        }
    }
}