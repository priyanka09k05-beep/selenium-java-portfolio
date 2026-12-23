package tests;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountsOverviewPage;
import pages.LoginPage;
import pages.TransferFundPage;

import java.time.Duration;

public class TransferFundTest extends BaseTest {

    @Test
    public void transferFundsLinkOpensTransferPage(){

        LoginPage pg = new LoginPage(driver);
        pg.open();
        pg.login(username, password);

        AccountsOverviewPage AccPg = new AccountsOverviewPage(driver);
        AccPg.transferFundsLink();

        Boolean wait = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.titleContains("Transfer Funds"));

        Assert.assertTrue(wait,"Transfer Funds did not load after click on transfer funds");
    }

    @Test
    public void transferBetweenAccountsShowsConfirmation(){

        LoginPage pg = new LoginPage(driver);
        pg.open();
        pg.login(username, password);

        new AccountsOverviewPage(driver).transferFundsLink();

        TransferFundPage transferPage = new TransferFundPage(driver);
        transferPage.transferFundAmount("100", 1, 0);

        Assert.assertTrue(transferPage.isTransferComplete(), "Transfer Complete message not shown");


    }
}
