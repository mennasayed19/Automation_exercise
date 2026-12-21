package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductsPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(css = "a[href='/products']")
    WebElement productsButton;

    @FindBy(xpath = "//h2[contains(.,'All Products')]")
    WebElement allProductsHeading;

    @FindBy(css = ".features_items .product-image-wrapper")
    List<WebElement> productsList;

    @FindBy(xpath = "//a[contains(@href,'/product_details/') and normalize-space()='View Product']")
    List<WebElement> viewProductButtons;


    public ProductsPage(WebDriver driver) {
        this.driver = driver;

        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }


    public void openProducts() {
        productsButton.click();
    }

    public boolean isAllProductsDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOf(allProductsHeading)
        ).isDisplayed();
    }

    public boolean areProductsVisible() {
        return !productsList.isEmpty();
    }

    public void clickViewProduct(int index) {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        viewProductButtons.get(index)
                )
        ).click();
    }
}