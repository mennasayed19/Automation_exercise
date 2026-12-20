
package tests;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;
import pages.SignupPage;
import pages.AccountPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterLoginTest extends BaseTest {

    String name = "Menna";
    String password = "Test@12345";

    String email;

    // Helper method to register a new user

    public String registerNewUser() {

        String uniqueEmail =
                "menna" + System.currentTimeMillis() + "@gmail.com";

        HomePage home = new HomePage(driver);

        LoginPage login = new LoginPage(driver);

        SignupPage signup = new SignupPage(driver);

        AccountPage account = new AccountPage(driver);

        home.clickSignupLogin();

        Assert.assertTrue(login.isSignupHeadingVisible());

        login.signup(name, uniqueEmail);

        signup.createAccount(
                password,
                "Menna",
                "Sayed",
                "Cairo"
        );

        Assert.assertTrue(signup.isAccountCreated());

        account.clickContinue();

        Assert.assertTrue(account.isLoggedIn());

        return uniqueEmail;
    }


    // TC01: Register User

    @Test
    public void testRegisterUser() {

        HomePage home = new HomePage(driver);

        LoginPage login = new LoginPage(driver);

        AccountPage account = new AccountPage(driver);

        sleep(2);

        home.clickSignupLogin();

        sleep(2);

        Assert.assertTrue(login.isSignupHeadingVisible());

        email = "menna" + System.currentTimeMillis() + "@gmail.com";

        login.signup(name, email);

        sleep(2);

        SignupPage signup = new SignupPage(driver);

        signup.createAccount(
                password,
                "Menna",
                "Sayed",
                "Cairo"
        );

        sleep(3);

        Assert.assertTrue(signup.isAccountCreated());

        account.clickContinue();

        sleep(2);

        Assert.assertTrue(account.isLoggedIn());

        account.deleteAccount();

        sleep(2);

        Assert.assertTrue(account.isAccountDeleted());
    } // TC02: Login with correct email and password



    @Test
    public void testLoginWithCorrectCredentials() {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        AccountPage account = new AccountPage(driver);

        sleep(2);

        Assert.assertTrue(home.isHomePageVisible());

        // Create an existing user first
        email = registerNewUser();

        sleep(2);

        // Logout
        account.logout();

        sleep(2);

        // Login again
        Assert.assertTrue(login.isLoginHeadingVisible());

        login.login(email, password);

        sleep(3);

        Assert.assertTrue(account.isLoggedIn());

        sleep(2);

        account.deleteAccount();

        sleep(2);

        Assert.assertTrue(account.isAccountDeleted());
    }
    // TC03: Login with incorrect email and password

    @Test
    public void testLoginWithIncorrectCredentials() {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        sleep(2);

        Assert.assertTrue(home.isHomePageVisible());

        home.clickSignupLogin();

        sleep(2);

        Assert.assertTrue(login.isLoginHeadingVisible());

        login.login(
                "wrongemail123@gmail.com",
                "WrongPassword123"
        );

        sleep(3);

        Assert.assertTrue(
                login.isInvalidLoginMessageVisible()
        );
    }// TC04: Logout User

    @Test
    public void testLogoutUser() {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        AccountPage account = new AccountPage(driver);

        sleep(2);

        Assert.assertTrue(home.isHomePageVisible());

        // Register and login
        email = registerNewUser();

        sleep(2);

        // Logout
        account.logout();

        sleep(2);

        Assert.assertTrue(
                login.isLoginHeadingVisible()
        );
    }

    @Test
    public void testRegisterWithExistingEmail() {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        AccountPage account = new AccountPage(driver);

        sleep(2);

        Assert.assertTrue(home.isHomePageVisible());

        // Create an account first
        email = registerNewUser();

        sleep(2);

        // Logout from existing account
        account.logout();

        sleep(2);

        // Try registering with the same email
        home.clickSignupLogin();

        sleep(2);

        Assert.assertTrue(login.isSignupHeadingVisible());

        login.signup(name, email);

        sleep(3);

        // Verify error message
        Assert.assertTrue(
                login.isExistingEmailMessageVisible()
        );
    }
}
