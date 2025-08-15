package homepages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class orangeHrmDashboard {
    WebDriver driver;
    WebDriverWait wait;

    public orangeHrmDashboard(WebDriver driver) {this.driver=driver; wait = new WebDriverWait(driver, Duration.ofSeconds(10));  }

    //locators
    private By adminButton = By.cssSelector("li.oxd-main-menu-item-wrapper:first-child");


    //Actions
    // Click on the Admin button and navigate to AdminPage
    public adminPage clickadminbutton(){
        // Wait until the Admin button is clickable before clicking
        wait.until(ExpectedConditions.elementToBeClickable(adminButton)).click();
        return new adminPage(driver);
    }

}
