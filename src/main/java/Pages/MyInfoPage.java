package Pages;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyInfoPage extends BasePage {

    public MyInfoPage(WebDriver driver){
        super(driver);
    }

    By myInfoMenu = By.xpath("//span[text()='My Info']");

    public void clickMyInfo(){
        click(myInfoMenu);
    }

}
