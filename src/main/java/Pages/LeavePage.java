package Pages;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LeavePage extends BasePage {

    private WebDriverWait wait;

    public LeavePage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private final By profileDropDown = By.xpath("//p[@class='oxd-userdropdown-name']");
    private final By userLogOut = By.linkText("Logout");

    public void userLogOutProfile() {
        wait.until(ExpectedConditions.elementToBeClickable(profileDropDown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(userLogOut)).click();
    }
}
