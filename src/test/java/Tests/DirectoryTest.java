package Tests;

import Base.BaseTest;
import Pages.DirectoryPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DirectoryTest extends BaseTest {

    private DirectoryPage directoryPage;

    @BeforeMethod(alwaysRun = true)
    public void setUpDirectory() {
        loginAsAdmin();
        directoryPage = new DirectoryPage(driver);
        directoryPage.navigateToDirectory();
    }

    @Test(priority = 1)
    public void verifyDirectoryPageLoadsWithEmployees() {
        Assert.assertTrue(directoryPage.isDirectoryPageDisplayed(), "Directory page should be displayed.");
        Assert.assertTrue(directoryPage.getEmployeeCardCount() > 0, "At least one employee card should be visible.");
    }

    @Test(priority = 2)
    public void verifySearchByEmployeeName() {
        String firstName = directoryPage.getFirstEmployeeCardName().split("\\s+")[0];

        directoryPage.selectEmployeeName(firstName);
        directoryPage.clickSearch();

        Assert.assertTrue(directoryPage.getEmployeeCardCount() >= 1, "Search should return at least one employee.");
        Assert.assertTrue(
                directoryPage.getFirstEmployeeCardName().toLowerCase().contains(firstName.toLowerCase()),
                "Returned card should match searched employee name."
        );
    }

    @Test(priority = 3)
    public void verifySearchByJobTitle() {
        directoryPage.selectJobTitle("QA Engineer");
        directoryPage.clickSearch();

        String status = directoryPage.getRecordsFoundText();
        Assert.assertTrue(
                status.contains("Record") || status.contains("No Records Found"),
                "Expected valid search result summary, got: " + status
        );
    }

    @Test(priority = 4)
    public void verifyEmployeeSideDrawerOpensOnCardClick() {
        String expectedName = directoryPage.getFirstEmployeeCardName();
        directoryPage.clickFirstEmployeeCard();

        Assert.assertEquals(
                directoryPage.getSideDrawerEmployeeName(),
                expectedName,
                "Side drawer should show the clicked employee's name."
        );
    }

    @Test(priority = 5)
    public void verifyResetButtonRestoresEmployeeList() {
        int initialCount = directoryPage.getEmployeeCardCount();

        String firstName = directoryPage.getFirstEmployeeCardName().split("\\s+")[0];
        directoryPage.selectEmployeeName(firstName);
        directoryPage.clickSearch();

        directoryPage.clickReset();
        Assert.assertEquals(
                directoryPage.getEmployeeCardCount(),
                initialCount,
                "Reset should restore the full list of employee cards."
        );
    }
}