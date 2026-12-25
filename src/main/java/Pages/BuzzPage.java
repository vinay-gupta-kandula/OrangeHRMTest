package Pages;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BuzzPage extends BasePage {

    public BuzzPage(WebDriver driver) {
        super(driver);
    }

    private By buzzMenu = By.xpath("//a[contains(@href,'viewBuzz')]");

    private By postInput = By.xpath("//textarea[@placeholder=\"What's on your mind?\"]");

    private By postButton = By.xpath("//button[@type='submit' and normalize-space()='Post']");

    private By mostRecentPost = By.xpath("//button[normalize-space()='Most Recent Posts']");

    private By mostLikedPost = By.xpath("//button[normalize-space()='Most Liked Posts']");

    private By mostCommentedPost = By.xpath("//button[normalize-space()='Most Commented Posts']");

    private By latestPostText = By.xpath("(//p[contains(@class,'orangehrm-buzz-post-body-text')])[1]");

    private By latestLikeButton = By.xpath("//div[@class='orangehrm-buzz-newsfeed']//div[1]//div[1]//div[3]//div[1]//div[1]//*[name()='svg']");

    private By latestLikeCount = By.xpath("(//div[contains(@class,'orangehrm-buzz-newsfeed')]//p[contains(normalize-space(),'Like')])[1]");

    public void clickBuzz() {
        click(buzzMenu);
    }

    public void enterPostMessage(String message) {
        sendText(postInput, message);
    }

    public void clickPostButton() {
        click(postButton);
    }

    public void clickMostRecentPost() {
        click(mostRecentPost);
    }

    public void clickMostLikedPost() {
        click(mostLikedPost);
    }

    public void clickMostCommentedPost() {
        click(mostCommentedPost);
    }

    public void createPost(String message) {
        enterPostMessage(message);
        clickPostButton();
    }

    public String getEnteredMessage() {
        return waitForElementVisible(postInput)
                .getDomProperty("value");
    }

    public boolean waitForPostSubmission() {

        WebDriverWait postWait =
                new WebDriverWait(driver, Duration.ofSeconds(30));

        try {
            return postWait
                    .ignoring(StaleElementReferenceException.class)
                    .until(driver ->
                            "".equals(driver.findElement(postInput)
                                    .getDomProperty("value"))
                    );
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void refreshNewsfeed() {
        driver.navigate().refresh();
        waitForElementVisible(postInput);
        clickMostRecentPost();
    }

    public String getMostRecentPostText() {
        return getText(latestPostText);
    }

    public void waitForLatestPost(String message) {

        WebDriverWait postWait =
                new WebDriverWait(driver, Duration.ofSeconds(30));

        postWait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        latestPostText, message
                )
        );
    }

    public void likeLatestPost() {
        click(latestLikeButton);
    }

    public int getLatestLikeCount() {

        String likeText = getText(latestLikeCount);

        return Integer.parseInt(
                likeText.replaceAll("[^0-9]", "")
        );
    }

    public boolean waitForLikeCountIncrease(int previousCount) {

        WebDriverWait likeWait =
                new WebDriverWait(driver, Duration.ofSeconds(30));

        try {
            return likeWait
                    .ignoring(StaleElementReferenceException.class)
                    .until(driver ->
                            getLatestLikeCount() == previousCount + 1
                    );
        } catch (TimeoutException e) {
            return false;
        }
    }
}