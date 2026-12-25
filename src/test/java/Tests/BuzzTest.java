package Tests;

import Base.BaseTest;
import Pages.BuzzPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BuzzTest extends BaseTest {

    private final String message =
            "1231_Hello_" + System.currentTimeMillis();

    @Test(priority = 1)
    public void createPostTest() {

        loginAsAdmin();

        BuzzPage buzzPage = new BuzzPage(driver);

        buzzPage.clickBuzz();
        buzzPage.waitForUrlContains("viewBuzz");

        Assert.assertTrue(
                buzzPage.verifyCurrentUrl("viewBuzz"),
                "Buzz navigation failed"
        );

        buzzPage.clickMostRecentPost();

        buzzPage.enterPostMessage(message);

        Assert.assertEquals(
                buzzPage.getEnteredMessage(),
                message,
                "Message was not entered correctly"
        );

        System.out.println("Entered Message: " + message);

        buzzPage.clickPostButton();

        System.out.println("Post button clicked");

        Assert.assertTrue(
                buzzPage.waitForPostSubmission(),
                "Textarea was not cleared after submission"
        );

        System.out.println("Textarea cleared successfully");

        buzzPage.refreshNewsfeed();

        System.out.println("Newsfeed refreshed");

        buzzPage.waitForLatestPost(message);

        String latestPost = buzzPage.getMostRecentPostText();

        System.out.println("Expected Post: " + message);
        System.out.println("Latest Post: " + latestPost);

        Assert.assertEquals(
                latestPost,
                message,
                "Created post is not displayed at the top"
        );

        System.out.println("Post creation test passed");
    }

    @Test(priority = 2, dependsOnMethods = "createPostTest")
    public void likePostTest() {

        loginAsAdmin();

        BuzzPage buzzPage = new BuzzPage(driver);

        buzzPage.clickBuzz();
        buzzPage.waitForUrlContains("viewBuzz");

        buzzPage.clickMostRecentPost();

        buzzPage.waitForLatestPost(message);

        Assert.assertEquals(
                buzzPage.getMostRecentPostText(),
                message,
                "Incorrect post selected for Like operation"
        );

        int previousCount = buzzPage.getLatestLikeCount();

        System.out.println("Previous Like Count: " + previousCount);

        buzzPage.likeLatestPost();

        System.out.println("Like button clicked");

        boolean countIncreased =
                buzzPage.waitForLikeCountIncrease(previousCount);

        int currentCount = buzzPage.getLatestLikeCount();

        System.out.println("Current Like Count: " + currentCount);

        Assert.assertTrue(
                countIncreased,
                "Like count did not increase"
        );

        Assert.assertEquals(
                currentCount,
                previousCount + 1,
                "Incorrect Like count"
        );

        Assert.assertEquals(
                buzzPage.getMostRecentPostText(),
                message,
                "Latest post changed during Like operation"
        );

        System.out.println("Like post test passed");
    }
}