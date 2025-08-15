package base;

import homepages.loginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.util.HashMap;
import java.util.Map;

public class baseSteps {
    public WebDriver driver ;
    public loginPage loginPage;
    ChromeOptions Options;
    @BeforeClass
    public void setup(){
        // Disabled Chrome's password saving and leak detection popups, Because they appear during automation and cause test failures
        Options= new ChromeOptions();
        Map<String,Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("profile.credentials_enable_service", false);
        Options.setExperimentalOption("prefs", prefs);
        //Navigate to the website
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(Options);
        loginPage = new loginPage(driver);
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");
    }

    @AfterClass
    public void closebrowser(){
        driver.quit();
    }
}
