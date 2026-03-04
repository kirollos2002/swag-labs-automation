package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    private static final String VALID_USERNAME   = "standard_user";
    private static final String VALID_PASSWORD   = "secret_sauce";
    private static final String INVALID_USERNAME = "invalid_user";
    private static final String INVALID_PASSWORD = "wrong_password";

    /**
     TC01 - Verify Successful Login
     */
    @Test(description = "TC01 - Verify successful login with valid credentials")
    public void verifySuccessfulLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USERNAME, VALID_PASSWORD);

        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory.html"),
                "User should be redirected to the inventory page after successful login");
    }

    /**
     TC02 - Verify Invalid Login
     */
    @Test(description = "TC02 - Verify error message for invalid credentials")
    public void verifyInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(INVALID_USERNAME, INVALID_PASSWORD);

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message should be displayed for invalid credentials");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"),
                "Error message should contain 'Username and password do not match'");
    }

    /**
     TC03 - Verify Login Without Password
     */
    @Test(description = "TC03 - Verify error message when password field is empty")
    public void verifyLoginWithoutPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USERNAME, "");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message should be displayed when password is empty");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Password is required"),
                "Error message should contain 'Password is required'");
    }
}
