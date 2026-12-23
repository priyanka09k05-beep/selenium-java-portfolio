package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.AccountsOverviewPage;
import pages.BillPayPage;
import pages.LoginPage;

public class BillPayTest extends BaseTest {


    @DataProvider(name = "payee")
    public Object[][] payees()
    {

        return new Object[][]{
                {"Toronto Hydro",   "14 Carlton St",   "Toronto",   "ON",  "M5B 1K5", "416-542-8000", "55501","55501", "120.50"},
                {"Rogers Wireless", "333 Bloor St E",  "Toronto",   "ON",  "M4W 1G9", "416-935-1100", "55502", "55502","85.00"},
                {"City Water",      "2 Wellington St", "Brampton",  "ON",  "L6Y 4R2", "905-874-2000", "55503", "55503","42.75"}
    };
    }

    @Test(dataProvider = "payee")
    public void payBillShowsConfirmation(String name, String address, String city, String state,
                                         String zip, String phone, String account,String vAccount, String amount) {
        LoginPage pg = new LoginPage(driver);
        pg.open();
        pg.login(username, password);
        new AccountsOverviewPage(driver).BillPayLink();

        BillPayPage billPay = new BillPayPage(driver);
        billPay.payBill(name, address, city, state, zip, phone, account, vAccount, amount, 0);

        Assert.assertTrue(billPay.isBillPaymentComplete(),"Bill Payment complete message is not shown");

    }

    @Test
    public void invalidAccountNumberShowsError(){
        LoginPage pg = new LoginPage(driver);
        pg.open();
        pg.login(username, password);
        new AccountsOverviewPage(driver).BillPayLink();

        BillPayPage billPay = new BillPayPage(driver);
        billPay.payBill("Toronto Hydro",   "14 Carlton St",   "Toronto",   "ON",
                "M5B 1K5", "416-542-8000", "abc", "55501","120.50",0);


        Assert.assertEquals(billPay.getAccountAccurate(),"Please enter a valid number.");


    }

    @Test
    public void mismatchedAccountNumbersShowError(){

        LoginPage pg = new LoginPage(driver);
        pg.open();
        pg.login(username, password);
        new AccountsOverviewPage(driver).BillPayLink();

        BillPayPage billPay = new BillPayPage(driver);
        billPay.payBill("Toronto Hydro",   "14 Carlton St",   "Toronto",   "ON",
                "M5B 1K5", "416-542-8000", "55501", "501","120.50",0);


        Assert.assertEquals(billPay.getVerifyAccountAccurate(),"The account numbers do not match.");

    }

    @Test
    public void invalidAmountShowsError(){

        LoginPage pg = new LoginPage(driver);
        pg.open();
        pg.login(username, password);
        new AccountsOverviewPage(driver).BillPayLink();

        BillPayPage billPay = new BillPayPage(driver);
        billPay.payBill("Toronto Hydro",   "14 Carlton St",   "Toronto",   "ON",
                "M5B 1K5", "416-542-8000", "55501", "501","rfo",0);


        Assert.assertEquals(billPay.getAmountAccurate(),"Please enter a valid amount.");

    }
}