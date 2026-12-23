package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountsOverviewPage;
import pages.LoginPage;
import pages.OpenNewAccountPage;

public class OpenNewAccountTest  extends BaseTest {


    @Test
    public void openNewAccountClick(){

        LoginPage pg = new LoginPage(driver);
        pg.open();
        pg.login(username, password);
        new AccountsOverviewPage(driver).openNewAccountLink();

        OpenNewAccountPage openNewAccPg = new OpenNewAccountPage(driver);
        openNewAccPg.OpenNewAccount(0,0);

        Assert.assertTrue(openNewAccPg.isCompleted(), "Transfer Complete message not shown");


    }




}
