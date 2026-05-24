package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    private final By dashboardHeader = By.xpath("//h6[normalize-space()='Dashboard']");

    protected DashboardPage(WebDriver driver) {
        super(driver);
        waitForVisible(dashboardHeader);
    }

    public boolean isDashboardHeaderDisplayed() {
        return find(dashboardHeader).isDisplayed();
    }
}
