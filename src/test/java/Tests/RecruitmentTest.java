package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.RecruitmentPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RecruitmentTest extends BaseTest {

    @Test(priority = 1)
    public void verifyVacanciesTableLoads() {
        loginAsAdmin();

        RecruitmentPage recruitmentPage = new RecruitmentPage(driver);
        recruitmentPage.openRecruitment();
        recruitmentPage.clickVacanciesTab();

        Assert.assertTrue(recruitmentPage.isTableDisplayed(), "Vacancies table failed to load.");
    }

    @Test(priority = 2)
    public void verifyCandidateStatusFilter() {
        loginAsAdmin();

        RecruitmentPage recruitmentPage = new RecruitmentPage(driver);
        recruitmentPage.openRecruitment();
        recruitmentPage.clickCandidatesTab();
        recruitmentPage.selectCandidateStatus("Shortlisted");
        recruitmentPage.clickSearch();

        Assert.assertTrue(recruitmentPage.isPageUpdatedCleanly(), "Candidates page did not update cleanly after search.");
    }
}
