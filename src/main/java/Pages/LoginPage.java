package Pages;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By username = By.xpath("//input[@name='username']");
    private By password = By.xpath("//input[@name='password']");
    private By loginButton = By.xpath("//button[@type='submit']");
    private By errorMessage = By.xpath("//div[@class='oxd-alert-content oxd-alert-content--error']");
    private By requiredMessage = By.xpath("//span[contains(@class,'oxd-input-field-error-message')]");
    private final By dashboardHeading = By.xpath("//h6[text()='Dashboard']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String user) {
        sendText(username, user);
    }

    public void enterPassword(String pass) {
        sendText(password, pass);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public String getRequiredMessage() {
        return getText(requiredMessage);
    }

    public boolean isLoginButtonClickable() {
        return clickable(loginButton);
    }

    public String getDashboardTitle() {
        waitForUrlContains("/dashboard");
        return getText(dashboardHeading);
    }
}