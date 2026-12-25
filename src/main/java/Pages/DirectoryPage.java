package Pages;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class DirectoryPage extends BasePage {

    private final By directoryMenu = By.xpath("//span[text()='Directory']");
    private final By pageHeader = By.xpath("//h6[text()='Directory']");

    private final By employeeNameInput = By.xpath("//input[@placeholder='Type for hints...']");
    private final By jobTitleDropdown = By.xpath("//label[text()='Job Title']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]");
    private final By locationDropdown = By.xpath("//label[text()='Location']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]");
    private final By listboxOptions = By.xpath("//div[@role='listbox']//div[@role='option']");

    private final By searchBtn = By.xpath("//button[@type='submit']");
    private final By resetBtn = By.xpath("//button[@type='reset']");
    private final By loadingSpinner = By.cssSelector(".oxd-loading-spinner");

    private final By recordsFoundText = By.xpath("//span[contains(.,'Record') or contains(.,'No Records Found')]");
    private final By employeeCards = By.cssSelector(".orangehrm-directory-card");
    private final By employeeCardNames = By.cssSelector(".orangehrm-directory-card-header");
    private final By sideDrawer = By.cssSelector(".orangehrm-corporate-directory-sidebar");
    private final By sideDrawerName = By.cssSelector(".orangehrm-corporate-directory-sidebar .orangehrm-directory-card-header");

    public DirectoryPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToDirectory() {
        click(directoryMenu);
        waitForUrlContains("directory");
        waitForElementVisible(pageHeader);
        waitForLoaderToDisappear();
    }

    public boolean isDirectoryPageDisplayed() {
        return isDisplayed(pageHeader) && verifyCurrentUrl("directory");
    }

    public void selectEmployeeName(String partialName) {
        sendText(employeeNameInput, partialName);

        wait.until(d -> {
            List<WebElement> options = d.findElements(listboxOptions);
            return !options.isEmpty() && !options.get(0).getText().contains("Searching");
        });

        List<WebElement> options = driver.findElements(listboxOptions);
        for (WebElement option : options) {
            if (option.getText().toLowerCase().contains(partialName.toLowerCase())) {
                option.click();
                return;
            }
        }
        throw new RuntimeException("No auto-suggest option matched: " + partialName);
    }

    public void selectJobTitle(String jobTitle) {
        selectFromCustomDropdown(jobTitleDropdown, jobTitle);
    }

    public void selectLocation(String location) {
        selectFromCustomDropdown(locationDropdown, location);
    }

    private void selectFromCustomDropdown(By dropdownLocator, String optionText) {
        click(dropdownLocator);
        waitForElementVisible(listboxOptions);

        List<WebElement> options = driver.findElements(listboxOptions);
        for (WebElement option : options) {
            if (option.getText().trim().equalsIgnoreCase(optionText)) {
                option.click();
                return;
            }
        }
        throw new RuntimeException("Option not found in dropdown: " + optionText);
    }

    public void clickSearch() {
        click(searchBtn);
        waitForLoaderToDisappear();
    }

    public void clickReset() {
        click(resetBtn);
        waitForLoaderToDisappear();
    }

    public String getRecordsFoundText() {
        return getText(recordsFoundText).trim();
    }

    public int getEmployeeCardCount() {
        return driver.findElements(employeeCards).size();
    }

    public String getFirstEmployeeCardName() {
        return getText(employeeCardNames).trim();
    }

    public void clickFirstEmployeeCard() {
        click(employeeCards);
        waitForElementVisible(sideDrawer);
    }

    public String getSideDrawerEmployeeName() {
        return getText(sideDrawerName).trim();
    }

    private void waitForLoaderToDisappear() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingSpinner));
    }
}