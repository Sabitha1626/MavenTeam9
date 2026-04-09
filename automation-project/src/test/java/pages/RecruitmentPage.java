package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RecruitmentPage {

    WebDriver driver;
    WebDriverWait wait;

    public RecruitmentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    By recruitmentMenu = By.xpath("//span[normalize-space()='Recruitment']");
    By addButton = By.xpath("//button[normalize-space()='Add']");
    By saveButton = By.xpath("//button[normalize-space()='Save']");

    By firstName = By.xpath("//input[@placeholder='First Name']");
    By middleName = By.xpath("//input[@placeholder='Middle Name']");
    By lastName = By.xpath("//input[@placeholder='Last Name']");

    By vacancyDropdown = By.xpath("(//div[contains(@class,'oxd-select-text-input')])[1]");
    By options = By.xpath("//div[@role='option']");

    By email = By.xpath("//label[text()='Email']/following::input[1]");
    By contact = By.xpath("//label[text()='Contact Number']/following::input[1]");
    By keywords = By.xpath("//label[text()='Keywords']/following::input[1]");
    By notes = By.xpath("//textarea");

    // Actions
    public void clickRecruitment() {
        wait.until(ExpectedConditions.elementToBeClickable(recruitmentMenu)).click();
    }

    public void clickAdd() {
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public void fillForm() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys("John");
        driver.findElement(middleName).sendKeys("K");
        driver.findElement(lastName).sendKeys("Doe");

        // Dropdown
        wait.until(ExpectedConditions.elementToBeClickable(vacancyDropdown)).click();

        // Wait and select option
        wait.until(ExpectedConditions.visibilityOfElementLocated(options));
        driver.findElements(options).get(0).click(); // first option

        driver.findElement(email).sendKeys("john@gmail.com");
        driver.findElement(contact).sendKeys("9876543210");
        driver.findElement(keywords).sendKeys("Automation Tester");
        driver.findElement(notes).sendKeys("Test candidate");

        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }
}