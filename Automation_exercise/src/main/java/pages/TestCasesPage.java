package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TestCasesPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(css = "a[href='/test_cases']")
    WebElement testCasesButton;

    @FindBy(xpath = "//h2[contains(.,'Test Cases')]")
    WebElement testCasesHeading;


    public TestCasesPage(WebDriver driver) {
        this.driver = driver;

        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }


    public void clickTestCases() {
        testCasesButton.click();
    }

    public boolean isTestCasesPageDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOf(testCasesHeading)
        ).isDisplayed();
    }
}
