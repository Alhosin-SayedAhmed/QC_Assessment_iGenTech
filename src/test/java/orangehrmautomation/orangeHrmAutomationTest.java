package orangehrmautomation;

import base.baseSteps;
import homepages.addUserPage;
import homepages.adminPage;
import homepages.orangeHrmDashboard;
import org.testng.Assert;
import org.testng.annotations.Test;
// This automation framework is implemented using:
// - Chrome browser
// - IntelliJ IDEA as the IDE
// - TestNG as the test framework
// - Applies the Page Object Model (POM) design pattern
// - The code is structured to be clean, modular, and maintainable
public class orangeHrmAutomationTest extends baseSteps {


    @Test
    public void  automationTestScript()  {
        // Login using : ○ Username: Admin ○ Password: admin123 ,Then click on login button
        loginPage.usernamevalidation("Admin");
        loginPage.passwordvalidation("admin123");
        orangeHrmDashboard orangeHrmDashboard = loginPage.clickintobutton();

        //Click on the Admin tab in the left-side menu
        adminPage adminPage = orangeHrmDashboard.clickadminbutton();

        //Capture the number of records found after the records appear , Then print them
        int recordsfound = adminPage.getRecordsCount();
        System.out.println("Number of records found =" + recordsfound);

        //Click on Add button after being clickable
        addUserPage addUserPage= adminPage.clickAdd();

        //Fill in required user data , Then Click on save button
        // Valid employee names include "A8DCo 4Ys 010Z", "ali ${lastname}", and "Timothy Lewis Amiano"; use them if any errors occur during testing
        addUserPage.addNewEmployee("ESS","Enabled","A8DCo 4Ys 010Z","Alhussain Sayed Ahmed","ALHussain123","ALHussain123");
        addUserPage.clickIntoSaveButton();

        //Verify that the number of records increased by 1
        int newRecordAfterAdd = adminPage.getRecordsCount();
        System.out.println("Number of new records after add new employee =" + newRecordAfterAdd);
        Assert.assertEquals(newRecordAfterAdd, recordsfound + 1, "Record count did not increase");

        //Search by the newly created username with available data , Then click on search button
        adminPage.userNameFieldSearch("Alhussain Sayed Ahmed");
        adminPage.searchUserRole("ESS");
        adminPage.employeeNameFieldSearch("A8DCo 4Ys 010Z"); //A8DCo 4Ys 010Z
        adminPage.searchStatus("Enabled");
        adminPage.clickIntoSearchButton();

        //Delete the user
        adminPage.deleteAddedUser();

        //Verify that the number of records decreased by 1
        int newRecordAfterdelete = adminPage.getRecordsCount();
        System.out.println("Number of new records after add new employee =" + newRecordAfterdelete);
        Assert.assertEquals(newRecordAfterdelete, recordsfound , "Record count did not decrease");

    }

}