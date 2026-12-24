package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{

    @Test
    public void validLoginTest(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        String actualTitle = loginPage.getDashboardTitle();
        Assert.assertEquals(actualTitle, "Dashboard");
    }

    @Test
    public void invalidPasswordTest(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "wrong123");
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertEquals(actualMessage, "Invalid credentials");
    }

    @Test
    public void emptyLoginTest(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLogin();
        String actualMessage = loginPage.getRequiredMessage();
        Assert.assertEquals(actualMessage, "Required");
    }
}