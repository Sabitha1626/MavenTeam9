package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.LoginPage;
import pages.PimPage;

import java.time.Duration;

public class PimTest {

    WebDriver driver;
    WebDriverWait wait;

    LoginPage loginPage;
    PimPage pimPage;

    @BeforeClass
    public void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        loginPage = new LoginPage(driver);
        pimPage = new PimPage(driver);

        // Wait login page
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));

        // Login
        loginPage.login("Admin", "admin123");

        // Wait dashboard
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Dashboard']")
        ));
    }

    @Test
    public void addEmployeeTest() {

        pimPage.openPIM();

        // Wait PIM page
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='PIM']")
        ));

        pimPage.clickAdd();

        // Wait Add Employee page
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Add Employee']")
        ));

        pimPage.addEmployee();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}