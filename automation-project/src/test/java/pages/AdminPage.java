package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class AdminPage {

    WebDriver driver;
    WebDriverWait wait;

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // 🔹 Menu
    By adminMenu = By.xpath("//span[normalize-space()='Admin']");

    // 🔹 Buttons
    By addBtn = By.xpath("//button[normalize-space()='Add']");
    By saveBtn = By.xpath("//button[normalize-space()='Save']");

    // 🔹 Form fields
    By userRoleDropdown = By.xpath("(//div[@class='oxd-select-text-input'])[1]");
    By statusDropdown = By.xpath("(//div[@class='oxd-select-text-input'])[2]");

    By employeeName = By.xpath("//input[@placeholder='Type for hints...']");
    By username = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");

    By password = By.xpath("(//input[@type='password'])[1]");
    By confirmPassword = By.xpath("(//input[@type='password'])[2]");

    // 🔹 Actions

    public void openAdmin() {
        wait.until(ExpectedConditions.elementToBeClickable(adminMenu)).click();
    }

    public void clickAddUser() {
        wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();
    }

    public void addUserDetails() {

        // ✅ Select User Role
        wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@role='option']//span[text()='Admin']")
        )).click();

        // ✅ Enter Employee Name (Auto suggestion)
        wait.until(ExpectedConditions.visibilityOfElementLocated(employeeName)).sendKeys("a");
        
        // wait for suggestion and click first option
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@role='listbox']//span")
        )).click();

        // ✅ Select Status
        wait.until(ExpectedConditions.elementToBeClickable(statusDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@role='option']//span[text()='Enabled']")
        )).click();

        // ✅ Username
        driver.findElement(username).sendKeys("testuser123");

        // ✅ Password
        driver.findElement(password).sendKeys("Test@123");

        // ✅ Confirm Password
        driver.findElement(confirmPassword).sendKeys("Test@123");

        // ✅ Save
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn)).click();
    }
    
}