package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.LoginPage;
import pages.DashboardPage;

import java.time.Duration;

public class DashboardTest {

    WebDriver driver;
    WebDriverWait wait;

    LoginPage loginPage;
    DashboardPage dashboardPage;

    @BeforeClass
    public void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);

        // Wait for login page
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));

        // Login
        loginPage.login("Admin", "admin123");

        // Wait for dashboard load
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Dashboard']")
        ));
    }

    @Test
    public void dashboardTest() {

        // Click Dashboard (optional, already on dashboard after login)
        dashboardPage.openDashboard();

        // Verify Dashboard is displayed
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard not loaded!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}