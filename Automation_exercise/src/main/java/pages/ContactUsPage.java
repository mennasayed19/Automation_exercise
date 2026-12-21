package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactUsPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(css = "a[href='/contact_us']")
    WebElement contactUsButton;

    @FindBy(xpath = "//h2[contains(.,'Get In Touch')]")
    WebElement getInTouchHeading;

    @FindBy(name = "name")
    WebElement nameInput;

    @FindBy(name = "email")
    WebElement emailInput;

    @FindBy(name = "subject")
    WebElement subjectInput;

    @FindBy(id = "message")
    WebElement messageInput;

    @FindBy(name = "upload_file")
    WebElement uploadFileInput;

    @FindBy(css = "[data-qa='submit-button']")
    WebElement submitButton;

    @FindBy(css = ".status.alert-success")
    WebElement successMessage;

    @FindBy(xpath = "//a[contains(@class,'btn') and normalize-space()='Home']")
    WebElement homeButton;


    public ContactUsPage(WebDriver driver) {
        this.driver = driver;

        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }


    public void openContactUs() {
        contactUsButton.click();
    }

    public boolean isGetInTouchDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOf(getInTouchHeading)
        ).isDisplayed();
    }

    public void fillContactForm(
            String name,
            String email,
            String subject,
            String message
    ) {

        nameInput.sendKeys(name);
        emailInput.sendKeys(email);
        subjectInput.sendKeys(subject);
        messageInput.sendKeys(message);
    }

    public void uploadFile(String filePath) {
        uploadFileInput.sendKeys(filePath);
    }

    public void submitForm() {
        submitButton.click();

        wait.until(ExpectedConditions.alertIsPresent());

        driver.switchTo().alert().accept();
    }

    public boolean isSuccessMessageDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOf(successMessage)
        ).isDisplayed();
    }

    public void clickHome() {
        homeButton.click();
    }
}