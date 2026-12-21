package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailsPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(css = ".product-information h2")
    WebElement productName;

    @FindBy(xpath = "//div[@class='product-information']/p[contains(.,'Category:')]")
    WebElement category;

    @FindBy(css = ".product-information span span")
    WebElement price;

    @FindBy(xpath = "//div[@class='product-information']/p[contains(.,'Availability:')]")
    WebElement availability;

    @FindBy(xpath = "//div[@class='product-information']/p[contains(.,'Condition:')]")
    WebElement condition;

    @FindBy(xpath = "//div[@class='product-information']/p[contains(.,'Brand:')]")
    WebElement brand;


    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;

        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }


    public boolean isProductDetailsDisplayed() {

        wait.until(
                ExpectedConditions.visibilityOf(productName)
        );

        return productName.isDisplayed()
                && category.isDisplayed()
                && price.isDisplayed()
                && availability.isDisplayed()
                && condition.isDisplayed()
                && brand.isDisplayed();
    }
}