package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountsOverviewPage;
import pages.LoginPage;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {

    private RegisterPage openRegisterPage() {
        LoginPage login = new LoginPage(driver);
        login.open();
        login.registerLink();
        return new RegisterPage(driver);
    }

    private void register(RegisterPage page, String username, String password, String confirm) {
        page.registerNewUser("Test", "User", "1 Test St", "Toronto", "ON", "M5V 1A1",
                "4165550000", "123-45-6789", username, password, confirm);
    }

    @Test
    public void newUserCanRegister() {
        String username = "user" + System.currentTimeMillis();

        RegisterPage registerPage = openRegisterPage();
        register(registerPage, username, "Pass123", "Pass123");

        Assert.assertTrue(registerPage.isRegistered(), "Registration success message not shown");
    }

    @Test
    public void mismatchedConfirmPasswordShowsError() {
        String username = "user" + System.currentTimeMillis();

        RegisterPage registerPage = openRegisterPage();
        register(registerPage, username, "Pass123", "Different999");

        Assert.assertEquals(registerPage.getConfirmPasswordCorrect(), "Passwords did not match.");
    }

    @Test
    public void existingUsernameShowsError() {
        String username = "user" + System.currentTimeMillis();

        // 1. Create the user, so we know it exists
        RegisterPage registerPage = openRegisterPage();
        register(registerPage, username, "Pass123", "Pass123");
        Assert.assertTrue(registerPage.isRegistered(), "Setup failed: first registration did not work");

        // 2. Log out, then try the same username again (matching passwords!)
        new AccountsOverviewPage(driver).logOut();
        RegisterPage secondAttempt = openRegisterPage();
        register(secondAttempt, username, "Pass123", "Pass123");

        Assert.assertEquals(secondAttempt.getRegisterUsernameExist(), "This username already exists.");
    }
}
