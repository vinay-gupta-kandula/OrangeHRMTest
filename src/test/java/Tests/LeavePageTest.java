package Tests;

import Base.BaseTest;
import Pages.LeavePage;
import Pages.LoginPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LeavePageTest extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(LeavePageTest.class);

    @Test
    public void userLoginPage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        String title = driver.getTitle();
        Assert.assertEquals("OrangeHRM", title);
    }


    @Test(dependsOnMethods = "userLoginPage")
    public void userLeavePage() {
        userLoginPage();
        LeavePage leavePage = new LeavePage(driver);
        leavePage.userLogOutProfile();
    }
}
