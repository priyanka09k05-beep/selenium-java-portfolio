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
                {"Toronto Hydro",   "14 Carlton St",   "Toronto",   "ON",  "M5B 1K5", "416-542-8000", "55501", "120.50"},
                {"Rogers Wireless", "333 Bloor St E",  "Toronto",   "ON",  "M4W 1G9", "416-935-1100", "55502", "85.00"},
                {"City Water",      "2 Wellington St", "Brampton",  "ON",  "L6Y 4R2", "905-874-2000", "55503", "42.75"}

    };
    }

    @Test(dataProvider = "payee")
    public void payBillShowsConfirmation(String name, String address, String city, String state,
                                         String zip, String phone, String account, String amount) {
        LoginPage pg = new LoginPage(driver);
        pg.open();
        pg.login("john","demo");
        new AccountsOverviewPage(driver).BillPayLink();

        BillPayPage billPay = new BillPayPage(driver);
        billPay.payBill(name, address, city, state, zip, phone, account, account, amount, 0);

        Assert.assertTrue(billPay.isBillPaymentComplete(),"Bill Payment complete message is not shown");

    }
}