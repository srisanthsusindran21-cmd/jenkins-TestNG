package com.Test;

import org.testng.annotations.Test;
import com.pages.Dashboardpage;
import com.pages.Loginpage;
import com.Utilities.DPExcel;

public class DashboardTests extends BaseTest {
    @Test(dataProvider = "excelData", dataProviderClass = DPExcel.class, description = "Verify Dashboard Page using Data Driven approach")
    public void dashboardTest(String username, String password) {
        // Use ThreadLocal driver
        Loginpage objLogin = new Loginpage(getDriver());
        // Login using Excel data
        objLogin.login(username, password);
        // Validate only for valid credentials
        if (username.equalsIgnoreCase("Admin")) {
            @SuppressWarnings("unused")
			Dashboardpage objDashboardpage = new Dashboardpage(getDriver());
         // Verify dashboard elements
            objDashboardpage.verifyDashboardPageTitle();
            objDashboardpage.verifyQuickLaunchOptions();
            }
            else {
                // Optional: skip invalid users for dashboard test
                System.out.println("Skipping username dashboard validation for invalid user: " + username);
            }
        }
    }