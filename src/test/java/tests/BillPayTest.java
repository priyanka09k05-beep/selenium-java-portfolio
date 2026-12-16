package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountsOverviewPage;
import pages.BillPayPage;
import pages.LoginPage;

public class BillPayTest extends BaseTest {


    @Test
    public void billPayClick(){
    LoginPage pg = new LoginPage(driver);
        pg.open();
        pg.login("john","demo");
        new AccountsOverviewPage(driver).BillPayLink();

        BillPayPage billPay = new BillPayPage(driver);
        billPay.payBill("Pri","16 gon","Bram","ton","sdgd",
                "123","1234","1234","45",2);

        Assert.assertTrue(billPay.isBillPaymentComplete(),"Bill Payment complete message is not shown");

    }
}