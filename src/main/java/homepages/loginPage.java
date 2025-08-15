package homepages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class loginPage {
    WebDriver driver;
    WebDriverWait wait;
    public loginPage(WebDriver driver) {
        this.driver=driver;wait = new WebDriverWait(driver, Duration.ofSeconds(10));// Explicit wait for up to 10 seconds
    }

    //locators
    private By username = By.cssSelector("input[name='username']");
    private By password = By.cssSelector("input[name='password']");
    private By loginButton = By.cssSelector(".oxd-button.oxd-button--medium.oxd-button--main.orangehrm-login-button");

    //Actions
    // Enter username after waiting until it is visible ,And once the username field is visible, the password field and login button usually appears immediately
    public void usernamevalidation(String validusername){
        wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(validusername);
    }
    public void passwordvalidation(String validpassword){
        driver.findElement(password).sendKeys(validpassword);

    }
    public orangeHrmDashboard clickintobutton(){
        driver.findElement(loginButton).click();
        return new orangeHrmDashboard(driver);
    }
}
