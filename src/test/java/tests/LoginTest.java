package tests;


import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @DataProvider(name ="logindata")
    public Object[][] logindata(){

        return new Object[][]{
                {"john","demo"},
                {"abc","123"},
                {"demo","john"}
        };
    }

        @Test(dataProvider = "logindata")
        public void validLoginShowsAccountsOverview(String username, String password) {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.open();
            loginPage.login(username, password);

//            boolean onAccountsPage = new WebDriverWait(driver, Duration.ofSeconds(10))
//                    .until(ExpectedConditions.visibilityOfElementLocated()
            Assert.assertEquals(loginPage.getErrorMessage(), "Accounts Overview page did not load after login");
        }

        @Test
        public void invalidLoginShowsError() {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.open();
            loginPage.login("wrongUser", "wrongPassword");

            Assert.assertEquals(loginPage.getErrorMessage(),
                    "The username and password could not be verified.");
        }

        @Test
        public void forgotLogin(){
            LoginPage loginPage = new LoginPage(driver);
            loginPage.open();
            loginPage.forgotLoginInfoLink();


            boolean onCustomerLookup = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.titleContains("Customer Lookup"));

            Assert.assertTrue(onCustomerLookup, "Customer LookUp page did not load");

        }

        @Test
        public void register(){
            LoginPage loginPage = new LoginPage(driver);
            loginPage.open();
            loginPage.registerLink();

            boolean onRegister;
            onRegister = new WebDriverWait(driver,Duration.ofSeconds(20))
                    .until(ExpectedConditions.titleContains("ParaBank | Register for Free Online Account Access"));

            Assert.assertTrue(onRegister, "Signing Up page did not load ");

        }

}
