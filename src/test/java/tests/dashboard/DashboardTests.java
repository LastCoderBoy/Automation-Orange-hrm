package tests.dashboard;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;

public class DashboardTests extends BaseTest {

    @Test
    public void testDashboard_ShouldShowDashboardHeader() {
        DashboardPage dashboardPage = loginPage.loginAsValidUser("Admin", "admin123");
        Assert.assertTrue(dashboardPage.isDashboardHeaderDisplayed());
    }

}
