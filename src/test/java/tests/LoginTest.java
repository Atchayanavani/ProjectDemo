package tests;

import base.BaseTest;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.ConfigReader;
import utils.ExtentReportManager;

/**
 * LoginTest — Test cases for the login page.
 * Extends BaseTest → gets automatic browser setup and teardown.
 */
public class LoginTest extends BaseTest {

    // ── Positive Tests ────────────────────────────────────────────

    @Test(description = "Valid credentials should log in successfully",
          priority = 1)
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();

        String user = ConfigReader.get("username");
        String pass = ConfigReader.get("password");

        ExtentReportManager.getTest().log(Status.INFO,
            "Logging in as: " + user);

        loginPage.login(user, pass);

        Assert.assertTrue(loginPage.isLoginSuccessful(),
            "Login success message not visible after valid login");

        ExtentReportManager.getTest().log(Status.PASS,
            "Success message: " + loginPage.getSuccessMessage());
    }

    @Test(description = "After login, home page should be loaded",
          priority = 2)
    public void testHomePageLoadedAfterLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();
        loginPage.login(
            ConfigReader.get("username"),
            ConfigReader.get("password")
        );

        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isLoaded(),
            "Logout button not visible — home page not loaded");
        Assert.assertTrue(homePage.getHeaderText().toLowerCase().contains("secure"),
            "Page header doesn't contain 'Secure'. Actual: " + homePage.getHeaderText());
    }

    // ── Negative Tests ────────────────────────────────────────────

    @Test(description = "Wrong password should show error",
          priority = 3)
    public void testInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();
        loginPage.login("tomsmith", "wrongpassword123");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
            "Error message not displayed for wrong password");

        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Your password is invalid"),
            "Unexpected error message. Actual: " + error);
    }

    @Test(description = "Wrong username should show error",
          priority = 4)
    public void testInvalidUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();
        loginPage.login("invaliduser@test.com", ConfigReader.get("password"));

        Assert.assertTrue(loginPage.isErrorDisplayed(),
            "Error message not displayed for wrong username");
    }

    @Test(description = "Empty credentials should show error",
          priority = 5)
    public void testEmptyCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();
        loginPage.login("", "");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
            "Error message not displayed for empty credentials");
    }

    // ── Data-Driven Tests ─────────────────────────────────────────

    @Test(description = "Multiple invalid logins using DataProvider",
          dataProvider = "invalidCredentials",
          priority = 6)
    public void testMultipleInvalidLogins(String username, String password,
                                          String expectedError) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();
        loginPage.login(username, password);

        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains(expectedError),
            "Expected error '" + expectedError + "' but got: " + actualError);
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentialsProvider() {
        return new Object[][] {
            // { username,      password,       expected error substring }
            { "tomsmith",    "badpass",       "Your password is invalid" },
            { "wronguser",   "SuperSecretPassword!", "Your username is invalid" },
            { "",            "",              "Your username is invalid" }
        };
    }
}
