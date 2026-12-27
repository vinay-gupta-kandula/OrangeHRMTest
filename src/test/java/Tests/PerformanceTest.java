package Tests;

import Base.BaseTest;
import Pages.PerformancePage;
import org.testng.Assert;
import org.testng.annotations.Test;

class PerformanceTest extends BaseTest {

    @Test
    public void verifyMyReviewsTableTest() {

        loginAsAdmin();
        PerformancePage performancePage = new PerformancePage(driver);

        performancePage.navigateToMyReviews();

        Assert.assertTrue(
                performancePage.isMyReviewsDisplayed(),
                "My Reviews page is not displayed"
        );

        Assert.assertTrue(
                performancePage.isReviewsTableDisplayed(),
                "My Reviews table is not displayed"
        );

        System.out.println("My Reviews table loaded successfully");
    }

    @Test
    public void verifyMyTrackersPageTest() {

        loginAsAdmin();

        PerformancePage performancePage = new PerformancePage(driver);

        performancePage.navigateToMyTrackers();
        Assert.assertTrue(
                performancePage.isMyTrackersDisplayed(),
                "My Trackers page is not displayed"
        );

        System.out.println("My Trackers page displayed successfully");
    }
}