
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class AccountPage {

    WebDriver driver;
    WebDriverWait wait;

    By loggedIn =
            By.xpath("//a[contains(.,'Logged in as')]");

    By deleteAccount =
            By.cssSelector("a[href='/delete_account']");

    By logout =
            By.cssSelector("a[href='/logout']");

    By accountDeleted =
            By.xpath("//b[text()='Account Deleted!']");

    By continueButton =
            By.cssSelector("[data-qa='continue-button']");

    public AccountPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));
    }

    public boolean isLoggedIn() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loggedIn)
        ).isDisplayed();
    }

    public void deleteAccount() {

        wait.until(
                ExpectedConditions.elementToBeClickable(deleteAccount)
        ).click();
    }

    public void logout() {

        wait.until(
                ExpectedConditions.elementToBeClickable(logout)
        ).click();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public boolean isAccountDeleted() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(accountDeleted)
        ).isDisplayed();
    }

    public void clickContinue() {

        wait.until(
                ExpectedConditions.elementToBeClickable(continueButton)
        ).click();
    }
}
