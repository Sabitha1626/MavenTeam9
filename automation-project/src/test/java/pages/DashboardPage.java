package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class DashboardPage {

    WebDriver driver;
    WebDriverWait wait;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ✅ Locators
    By dashboardMenu = By.xpath("//span[normalize-space()='Dashboard']");
    By dashboardHeader = By.xpath("//h6[text()='Dashboard']");

    // ✅ Actions
    public void openDashboard() {
        wait.until(ExpectedConditions.elementToBeClickable(dashboardMenu)).click();
    }

    public boolean isDashboardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader)).isDisplayed();
    }
}