package tests;

import base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountsOverviewPage;
import pages.LoginPage;

import java.time.Duration;

public class TransferFundTest extends BaseTest {

    @Test
    public void TransferFund(){

        LoginPage pg = new LoginPage(driver);
        pg.open();
        pg.login("john","demo");

        AccountsOverviewPage AccPg = new AccountsOverviewPage(driver);
        AccPg.transferFundsLink();

        Boolean wait = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.titleContains("Transfer Funds"));

        Assert.assertTrue(wait,"Transfer Funds did not load after click on transfer funds");
    }

    @Test
    public void TransferFundBetweenAccounts(){

        LoginPage pg = new LoginPage(driver);
        pg.open();
        pg.login("john","demo");



        AccountsOverviewPage AccPg = new AccountsOverviewPage(driver);
        AccPg.transferFundsLink();


       String rsult = AccPg.transferFundAmount("100","12456","12678");

        Boolean wait = new WebDriverWait(driver,Duration.ofSeconds(10))
                .until(ExpectedConditions.titleContains(rsult));

        Assert.assertTrue(wait, "Transfer Not completed");
    }
}
