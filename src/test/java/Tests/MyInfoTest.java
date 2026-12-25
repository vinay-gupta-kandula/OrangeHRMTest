package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.MyInfoPage;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MyInfoTest extends BaseTest {


    @Test
    public void verifyMyInfoNavigation(){
        loginAsAdmin();
        MyInfoPage myInfo = new MyInfoPage(driver);

        myInfo.clickMyInfo();
        myInfo.waitForUrlContains("viewPersonalDetails");

        Assert.assertTrue(myInfo.verifyCurrentUrl("viewPersonalDetails"));
    }
}
