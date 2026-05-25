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

    @Test
    public void testDashboard_ShouldShowWidgets() {
        DashboardPage dashboardPage = loginPage.loginAsValidUser("Admin", "admin123");

        Assert.assertTrue(dashboardPage.isEmployeeDistributionBySubunitWidgetDisplayed(),
                "Employee Distribution By Subunit Widget is not displayed");
        Assert.assertTrue(dashboardPage.isEmployeeDistributionByLocationWidgetDisplayed(),
                "Employee Distribution By Location Widget is not displayed");
        Assert.assertTrue(dashboardPage.isTimeAtWorkWidgetDisplayed(),
                "Time At Work Widget is not displayed");
        Assert.assertTrue(dashboardPage.isMyActionsWidgetDisplayed(),
                "My Actions Widget is not displayed");
        Assert.assertTrue(dashboardPage.isQuickLaunchWidgetDisplayed(),
                "Quick Launch Widget is not displayed");
        Assert.assertTrue(dashboardPage.isBuzzLatestPostsWidgetDisplayed(),
                "Buzz Latest Posts Widget is not displayed");
    }
}
