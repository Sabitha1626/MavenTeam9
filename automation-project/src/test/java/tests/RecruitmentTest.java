package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.LoginPage;
import pages.RecruitmentPage;

import java.time.Duration;

public class RecruitmentTest {

    WebDriver driver;
    WebDriverWait wait;

    LoginPage loginPage;
    RecruitmentPage recruitmentPage;

    @BeforeClass
    public void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Initialize pages
        loginPage = new LoginPage(driver);
        recruitmentPage = new RecruitmentPage(driver);

        // Login
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        loginPage.login("Admin", "admin123");

        // Wait for Dashboard
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Dashboard']")
        ));
    }

    @Test
    public void addCandidateTest() {

        // Click Recruitment
        recruitmentPage.clickRecruitment();

        // Wait for Recruitment page
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Recruitment']")
        ));

        // Click Add
        recruitmentPage.clickAdd();

        // Wait for form
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='First Name']")
        ));

        // Fill form
        recruitmentPage.fillForm();
    }

    @AfterClass
    public void tearDown() {

        // ❌ No logout here

        driver.quit();
    }
}