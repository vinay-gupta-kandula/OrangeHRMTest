package Pages;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class RecruitmentPage extends BasePage {

    private WebDriverWait wait;

    public RecruitmentPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    By recruitmentMenu = By.xpath("//span[text()='Recruitment']");
    By vacanciesTab = By.xpath("//a[text()='Vacancies']");
    By candidatesTab = By.xpath("//a[text()='Candidates']");


    By statusDropdown = By.xpath("(//div[@class='oxd-select-text-input'])[4]");
    By searchButton = By.xpath("//button[@type='submit']");
    By resultsTable = By.cssSelector(".oxd-table");
    By recordsHeader = By.cssSelector(".orangehrm-horizontal-padding");

    public void openRecruitment() {
        click(recruitmentMenu);
    }

    public void clickVacanciesTab() {
        click(vacanciesTab);
    }

    public void clickCandidatesTab() {
        click(candidatesTab);
    }

    public void selectCandidateStatus(String status) {
        click(statusDropdown);
        By option = By.xpath("//div[@role='listbox']//span[text()='" + status + "']");
        click(option);
    }

    public void clickSearch() {
        click(searchButton);
    }

    public boolean isTableDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(resultsTable)).isDisplayed();
    }

    public boolean isPageUpdatedCleanly() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(resultsTable)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(recordsHeader)).isDisplayed();
    }
}
