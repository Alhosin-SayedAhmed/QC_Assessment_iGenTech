package homepages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class adminPage {
    WebDriver driver;
    WebDriverWait wait;

    public adminPage(WebDriver driver) { this.driver = driver ; this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    //locators
    private By roleDropdown = By.xpath("(//div[@class='oxd-select-wrapper'])[1]");
    private By statusDropdown = By.xpath("(//div[@class='oxd-select-wrapper'])[2]");
    private By numberOfRecords = By.xpath("//div[@class='oxd-table-body']/div");
    private By addButton = By.xpath("(//button[contains(@class,'oxd-button--secondary')])[2]");
    private By userNameSearch = By.xpath("//label[text()='Username']/../following-sibling::div//input");
    private By employeeNameSearch = By.xpath("//input[@placeholder='Type for hints...']");
    private By searchButton = By.xpath("//button[normalize-space()='Search']");
    private By deleteButton = By.xpath("(//i[@class='oxd-icon bi-trash'])[1]");
    private By confirmDeleteButton = By.xpath("//button[normalize-space()='Yes, Delete']");
    private By resetButton = By.xpath("//button[normalize-space()='Reset']");
    private By firstRecord = By.xpath("//div[@class='oxd-table-body']/div[1]");




    //Actions
    // Get the total number of records in the table
    public int getRecordsCount() {
        // Wait until the first record in the table is visible ,Then find all table rows and return the count
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstRecord));
        int count = driver.findElements(numberOfRecords).size();
        return count ;
    }

    // Click Add button to navigate to AddUserPage
    public addUserPage clickAdd() {
        // Wait until the Add button is clickable
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
        return new addUserPage(driver);
    }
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

    // Enter username in search field, Wait until the username input field is visible Then type the provided username
    public void userNameFieldSearch(String searchusernamefield){
        wait.until(ExpectedConditions.visibilityOfElementLocated(userNameSearch)).sendKeys(searchusernamefield);
        //once the userNameSearch field is visible, the other fields usually appears immediately
    }
    // Search by user role using dropdown ,Then Chooses the dropdown option that exactly matches the text provided as input
    public void searchUserRole(String text) {
        dropDownlist(roleDropdown, text);
    }

    // Search by employee name
    public void employeeNameFieldSearch(String searchEmployeename) {
        //Type the employee name in the search field ,Then select the exact employee name from the suggestion dropdown
        driver.findElement(employeeNameSearch).sendKeys(searchEmployeename);
        dropDownlist(employeeNameSearch,searchEmployeename);
    }

    // Search by status using dropdown,Then Chooses the dropdown option that exactly matches the text provided as input
    public void searchStatus(String text) {
        dropDownlist(statusDropdown, text);
    }

    // Click on Search button
    public void clickIntoSearchButton(){
        driver.findElement(searchButton).click();
    }

    // Delete the first added user and reset the table
    public void deleteAddedUser() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();     // Wait until delete button being Clickable then click the delete icon
        wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteButton)).click();// Wait until confirm delete button being Clickable then click the confirm delete icon
        wait.until(ExpectedConditions.elementToBeClickable(resetButton)).click();// Wait until reset button being Clickable then click the reset icon

    }

}
