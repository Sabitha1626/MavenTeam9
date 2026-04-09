package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.AdminPage;
import pages.LoginPage;

import java.time.Duration;

public class AdminTest {

    WebDriver driver;
    WebDriverWait wait;

    LoginPage loginPage;
    AdminPage adminPage;

    @BeforeClass
    public void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        loginPage = new LoginPage(driver);
        adminPage = new AdminPage(driver);

        // Login
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        loginPage.login("Admin", "admin123");

        // Wait dashboard load
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Dashboard']")
        ));
    }

    @Test
    public void addUserTest() {

        adminPage.openAdmin();

        // Wait Admin page
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Admin']")
        ));

        adminPage.clickAddUser();

        // Wait Add User form
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Add User']")
        ));

        adminPage.addUserDetails();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}