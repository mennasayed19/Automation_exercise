
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import pages.SignupPage;
import pages.AccountPage;

public class RegisterLoginTest extends BaseTest {

    String name = "Menna";

    // DataProvider
    @DataProvider(name = "LoginCredentials")
    public Object[][] LoginCredentials() {

        return new Object[][]{
                {"menY1@gmail.com", "Test@12345"},
                {"menna2@gmail.com", "Test@12345"},
                {"menna3@gmail.com", "Test@12345"},
                {"menna4@gmail.com", "Test@12345"},
                {"menna5@gmail.com", "Test@12345"}
        };
    }

    // Helper method to register a new user
    public void registerNewUser(String mail, String pass) {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        SignupPage signup = new SignupPage(driver);
        AccountPage account = new AccountPage(driver);

        home.clickSignupLogin();

        Assert.assertTrue(login.isSignupHeadingVisible());

        login.signup(name, mail);

        signup.createAccount(
                pass,
                "Menna",
                "Sayed",
                "Cairo"
        );

        Assert.assertTrue(signup.isAccountCreated());

        account.clickContinue();

        Assert.assertTrue(account.isLoggedIn());
    }

    // TC01: Register User
    @Test(dataProvider = "LoginCredentials")
    public void testRegisterUser(String mail, String pass) {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        SignupPage signup = new SignupPage(driver);
        AccountPage account = new AccountPage(driver);

        Assert.assertTrue(home.isHomePageVisible());

        home.clickSignupLogin();

        Assert.assertTrue(login.isSignupHeadingVisible());

        login.signup(name, mail);

        signup.createAccount(
                pass,
                "Menna",
                "Sayed",
                "Cairo"
        );

        Assert.assertTrue(signup.isAccountCreated());

        account.clickContinue();

        Assert.assertTrue(account.isLoggedIn());

        account.deleteAccount();

        Assert.assertTrue(account.isAccountDeleted());
    }

    // TC02: Register then Login with correct credentials
    @Test(dataProvider = "LoginCredentials")
    public void testLoginWithCorrectCredentials(String mail, String pass) {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        AccountPage account = new AccountPage(driver);

        Assert.assertTrue(home.isHomePageVisible());

        // Register new user
        registerNewUser(mail, pass);

        // Logout
        account.logout();

        // Verify Login Page
        Assert.assertTrue(login.isLoginHeadingVisible());

        // Login with the same credentials
        login.login(mail, pass);

        // Verify successful login
        Assert.assertTrue(account.isLoggedIn());

        // Delete Account
        account.deleteAccount();

        Assert.assertTrue(account.isAccountDeleted());
    }

    // TC03: Login with incorrect credentials
    @Test(dataProvider = "LoginCredentials")
    public void testLoginWithIncorrectCredentials(String mail, String pass) {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        Assert.assertTrue(home.isHomePageVisible());

        home.clickSignupLogin();

        Assert.assertTrue(login.isLoginHeadingVisible());

        login.login(mail, pass);

        Assert.assertTrue(
                login.isInvalidLoginMessageVisible()
        );
    }

    // TC04: Logout User
    @Test
    public void testLogoutUser() {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        AccountPage account = new AccountPage(driver);

        Assert.assertTrue(home.isHomePageVisible());

        // Register new user
        registerNewUser(
                "menna" + System.currentTimeMillis() + "@gmail.com",
                "Test@12345"
        );

        // Logout
        account.logout();

        // Verify Login Page
        Assert.assertTrue(login.isLoginHeadingVisible());
    }

    // TC05: Register with Existing Email
    @Test
    public void testRegisterWithExistingEmail() {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        AccountPage account = new AccountPage(driver);

        String existingEmail =
                "menna" + System.currentTimeMillis() + "@gmail.com";

        String password = "Test@12345";

        Assert.assertTrue(home.isHomePageVisible());

        // Register first account
        registerNewUser(existingEmail, password);

        // Logout
        account.logout();

        // Try registering with the same email
        home.clickSignupLogin();

        Assert.assertTrue(login.isSignupHeadingVisible());

        login.signup(name, existingEmail);

        // Verify existing email error
        Assert.assertTrue(
                login.isExistingEmailMessageVisible()
        );
    }
}
