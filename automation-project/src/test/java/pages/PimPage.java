package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class PimPage {

    WebDriver driver;
    WebDriverWait wait;

    public PimPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ✅ Locators
    By pimMenu = By.xpath("//span[normalize-space()='PIM']");
    By addBtn = By.xpath("//button[normalize-space()='Add']");

    By firstName = By.name("firstName");
    By middleName = By.name("middleName");
    By lastName = By.name("lastName");

    By employeeId = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");

    By saveBtn = By.xpath("//button[@type='submit']");

    // ✅ Actions
    public void openPIM() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
    }

    public void clickAdd() {
        wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();
    }

    public void addEmployee() {

        // Wait for form
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));

        driver.findElement(firstName).sendKeys("Test");
        driver.findElement(middleName).sendKeys("A");
        driver.findElement(lastName).sendKeys("User");

        // Optional: Employee ID
        driver.findElement(employeeId).clear();
        driver.findElement(employeeId).sendKeys("12345");

        // Save
        driver.findElement(saveBtn).click();
    }
}