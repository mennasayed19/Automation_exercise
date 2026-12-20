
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
            By.xpath("//a[contains(.,'Delete Account')]");

    By logout =
            By.xpath("//a[contains(.,'Logout')]");

    By accountDeleted =
            By.xpath("//b[text()='Account Deleted!']");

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

        driver.findElement(deleteAccount).click();
    }

    public void logout() {

        driver.findElement(logout).click();
    }

    public boolean isAccountDeleted() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(accountDeleted)
        ).isDisplayed();
    }

    By continueButton =
            By.cssSelector("[data-qa='continue-button']");

    public void clickContinue() {

        wait.until(
                ExpectedConditions.elementToBeClickable(continueButton)
        ).click();
    }

}
