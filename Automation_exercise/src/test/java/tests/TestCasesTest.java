package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TestCasesPage;

public class TestCasesTest extends BaseTest {
    @Test
    public void verifyTestCasesPage() {

        TestCasesPage testCases = new TestCasesPage(driver);

        testCases.clickTestCases();

        Assert.assertTrue(
                testCases.isTestCasesPageDisplayed()
        );
    }

}
