package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    private final By dashboardHeader = By.xpath("//h6[normalize-space()='Dashboard']");
    private final By timeAtWorkWidget = By.xpath("(//div[@class='oxd-sheet oxd-sheet--rounded oxd-sheet--white orangehrm-dashboard-widget'])[1]");
    private final By myActionsWidget = By.xpath("(//div[@class='oxd-sheet oxd-sheet--rounded oxd-sheet--white orangehrm-dashboard-widget'])[2]");
    private final By quickLaunchWidget = By.xpath("(//div[@class='oxd-sheet oxd-sheet--rounded oxd-sheet--white orangehrm-dashboard-widget'])[3]");
    private final By buzzLatestPostsWidget = By.xpath("(//div[@class='oxd-sheet oxd-sheet--rounded oxd-sheet--white orangehrm-dashboard-widget'])[4]");
    private final By employeeDistributionBySubunitWidget = By.xpath("(//div[@class='oxd-sheet oxd-sheet--rounded oxd-sheet--white orangehrm-dashboard-widget'])[5]");
    private final By employeeDistributionByLocationWidget = By.xpath("(//div[@class='oxd-sheet oxd-sheet--rounded oxd-sheet--white orangehrm-dashboard-widget'])[6]");

    protected DashboardPage(WebDriver driver) {
        super(driver);
        waitForVisible(dashboardHeader);
    }

    public boolean isDashboardHeaderDisplayed() {
        return find(dashboardHeader).isDisplayed();
    }

    public boolean isEmployeeDistributionBySubunitWidgetDisplayed() {
        return find(employeeDistributionBySubunitWidget).isDisplayed();
    }
    public boolean isEmployeeDistributionByLocationWidgetDisplayed() {
        return find(employeeDistributionByLocationWidget).isDisplayed();
    }
    public boolean isTimeAtWorkWidgetDisplayed() {
        return find(timeAtWorkWidget).isDisplayed();
    }
    public boolean isMyActionsWidgetDisplayed() {
        return find(myActionsWidget).isDisplayed();
    }
    public boolean isQuickLaunchWidgetDisplayed() {
        return find(quickLaunchWidget).isDisplayed();
    }
    public boolean isBuzzLatestPostsWidgetDisplayed() {
        return find(buzzLatestPostsWidget).isDisplayed();
    }
}
