package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PerformancePage {

    WebDriver driver;
    WebDriverWait wait;

    public PerformancePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }
    private By performanceMenu =
            By.xpath("//span[normalize-space()='Performance']");

    private By manageReviews =
            By.xpath("//span[normalize-space()='Manage Reviews']");

    private By myReviews =
            By.xpath("//*[normalize-space()='My Reviews']");

    private By myTrackers =
            By.xpath("//a[normalize-space()='My Reviews']");

    private By reviewsHeading =
            By.xpath("//h6[normalize-space()='My Reviews']");

    private By trackersHeading =
            By.xpath("//h6[normalize-space()='My Trackers']");

    private By reviewsTable =
            By.cssSelector("div[role='rowgroup']");

    public void clickPerformance() {
        wait.until(ExpectedConditions.elementToBeClickable(performanceMenu)).click();
    }
    public void navigateToMyReviews() {

        clickPerformance();

        wait.until(ExpectedConditions.elementToBeClickable(manageReviews)).click();

        wait.until(ExpectedConditions.elementToBeClickable(myReviews)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(reviewsHeading));
    }
    public boolean isMyReviewsDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(reviewsHeading)
        ).isDisplayed();
    }
    public boolean isReviewsTableDisplayed() {
        WebElement table = wait.until(
                ExpectedConditions.visibilityOfElementLocated(reviewsTable)
        );

        return table.isDisplayed();
    }

    // Navigate to My Trackers
    public void navigateToMyTrackers() {

        clickPerformance();

        wait.until(ExpectedConditions.elementToBeClickable(myTrackers)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(trackersHeading));
    }

    // Verify My Trackers page
    public boolean isMyTrackersDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(trackersHeading)
        ).isDisplayed();
    }
}