package Pages;

import Base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MyInfoPage extends BasePage {

    public MyInfoPage(WebDriver driver){
        super(driver);
    }

    By myInfoMenu = By.xpath("//span[text()='My Info']");
    By personalDetails = By.cssSelector(".orangehrm-edit-employee-content");
    By firstName = By.name("firstName");
    By firstNameRequired = By.xpath("//input[@name='firstName']/ancestor::div[contains(@class,'oxd-input-group')]//span[contains(@class,'oxd-input-field-error-message')]");
    By formLoader = By.cssSelector("div.oxd-form-loader");


    public void clickMyInfo(){
        click(myInfoMenu);
    }

    public boolean verifyPersonalTab(){
        return isDisplayed(personalDetails);
    }

    public void clearFirstName(){
        By formLoader = By.cssSelector("div.oxd-form-loader");

        // 1. Wait for the input to finish loading its existing text
        WebElement firstNameField = waitForElementVisible(firstName);
        wait.until(d -> {
            String val = firstNameField.getAttribute("value");
            return val != null && !val.trim().isEmpty();
        });

        // 2. Wait until ALL loaders disappear
        wait.until(ExpectedConditions.numberOfElementsToBe(formLoader, 0));

        // 3. Focus via JavaScript (never blocked by overlays), then select all & delete
        ((JavascriptExecutor) driver).executeScript("arguments[0].focus();", firstNameField);
        firstNameField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        firstNameField.sendKeys(Keys.BACK_SPACE);

        // 4. Tab out to trigger Vue's "Required" validation
//        firstNameField.sendKeys(Keys.TAB);
    }

    public boolean verifyFirstNameRequiredError() {
        try {
            return waitForElementVisible(firstNameRequired).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

}
