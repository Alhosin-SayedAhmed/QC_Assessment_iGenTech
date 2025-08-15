package homepages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class addUserPage {
    WebDriver driver;
    WebDriverWait wait;
    public addUserPage(WebDriver driver) {
        this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));// Explicit wait for up to 10 seconds
    }

    // Locators

    private By roleTextLocator = By.xpath("(//div[@class='oxd-select-wrapper']/div[1]/div[1])[1]");
    private By statusTextLocator = By.xpath("(//div[@class='oxd-select-wrapper']/div[1]/div[1])[2]");
    private By employeeNameField = By.xpath("//input[@placeholder='Type for hints...']");
    private By userNameField = By.xpath("//label[text()='Username']/../following-sibling::div//input");
    private By passwordField = By.xpath("//label[text()='Password']/../following-sibling::div//input");
    private By confirmPasswordField = By.xpath("//label[text()='Confirm Password']/../following-sibling::div//input");
    private By saveButton = By.xpath("//button[normalize-space()='Save']");



    //Actions

    //Select option from a dropdown
    private void dropDownlist(By locator , String text){
        // Wait until the dropdown element is clickable
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        // Build a locator for the option with the given visible text
        By optionLocator = By.xpath("//*[text()='" + text + "']");
        // Wait until the option is visible in the dropdown
        wait.until(ExpectedConditions.visibilityOfElementLocated(optionLocator));
        // Click the desired option
        driver.findElement(optionLocator).click();
    }

    // Add a new employee with all required fields
    public void addNewEmployee(String roleText,String statusText,String validEmployeename,String validusernamefield,String validpasswordfield,String confirmvalidpasswordfield){

        // Wait until the Role dropdown is visible before interacting , Once it is visible other fields are expected to appear immediately
        wait.until(ExpectedConditions.visibilityOfElementLocated(roleTextLocator));
        // Select the user role from the dropdown
        dropDownlist(roleTextLocator, roleText);
        // Select the status from the dropdown
        dropDownlist(statusTextLocator, statusText);
        // Enter the employee name in the input field,Then select the exact employee name from the suggestion dropdown
        driver.findElement(employeeNameField).sendKeys(validEmployeename);
        dropDownlist(employeeNameField,validEmployeename);
        // Enter the username
        driver.findElement(userNameField).sendKeys(validusernamefield);
        // Enter the password
        driver.findElement(passwordField).sendKeys(validpasswordfield);
        // Confirm the password
        driver.findElement(confirmPasswordField).sendKeys(confirmvalidpasswordfield);
    }

    // Click the Save button and navigate back to AdminPage
    public adminPage clickIntoSaveButton(){
        // Click Save to submit the new employee form
        driver.findElement(saveButton).click();
        return new adminPage(driver);
    }


}
