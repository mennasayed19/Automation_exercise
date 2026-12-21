
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class SignupPage {

    WebDriver driver;
    WebDriverWait wait;

    By password = By.cssSelector("[data-qa='password']");
    By firstName = By.cssSelector("[data-qa='first_name']");
    By lastName = By.cssSelector("[data-qa='last_name']");
    By address = By.cssSelector("[data-qa='address']");
    By country = By.cssSelector("[data-qa='country']");
    By state = By.cssSelector("[data-qa='state']");
    By city = By.cssSelector("[data-qa='city']");
    By zipcode = By.cssSelector("[data-qa='zipcode']");
    By mobile = By.cssSelector("[data-qa='mobile_number']");

    By createAccountButton =
            By.cssSelector("[data-qa='create-account']");

    public SignupPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(50));
    }

    public void createAccount(
            String userPassword,
            String fName,
            String lName,
            String userAddress) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(password)
        ).sendKeys(userPassword);

        // Select Title
        driver.findElement(By.id("id_gender1")).click();

        // Date of birth
        new Select(driver.findElement(By.id("days")))
                .selectByValue("10");

        new Select(driver.findElement(By.id("months")))
                .selectByValue("5");

        new Select(driver.findElement(By.id("years")))
                .selectByValue("2000");

        // Newsletter
        driver.findElement(By.id("newsletter")).click();

        // Personal Information
        driver.findElement(firstName).sendKeys(fName);

        driver.findElement(lastName).sendKeys(lName);

        driver.findElement(address).sendKeys(userAddress);

        // Country
        new Select(driver.findElement(country))
                .selectByVisibleText("India");

        driver.findElement(state).sendKeys("Cairo");

        driver.findElement(city).sendKeys("Cairo");

        driver.findElement(zipcode).sendKeys("12345");

        driver.findElement(mobile).sendKeys("01012345678");

        driver.findElement(createAccountButton).click();
    }

    public boolean isAccountCreated() {

        By successMessage =
                By.xpath("//b[text()='Account Created!']");

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMessage)
        ).isDisplayed();
    }
}
