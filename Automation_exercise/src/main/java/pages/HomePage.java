
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    By homeLogo = By.xpath("//a[contains(.,'Home')]");
    By signupLoginButton =
            By.xpath("//a[contains(.,'Signup / Login')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isHomePageVisible() {

        return driver.getTitle()
                .equals("Automation Exercise");
    }

    public void clickSignupLogin() {

        driver.findElement(signupLoginButton).click();
    }
}
