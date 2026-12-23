package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountsOverviewPage {

    private final WebDriver driver;

    private final By transferFunds = By.linkText("Transfer Funds");
    private final By openNewAccount = By.linkText("Open New Account");
    private final By billPay = By.linkText("Bill Pay");
    private final By logOut = By.linkText("Log Out");

    public AccountsOverviewPage(WebDriver driver){

        this.driver = driver;

    }

    public void transferFundsLink(){

        driver.findElement(transferFunds).click();

    }

    public void openNewAccountLink(){

        driver.findElement(openNewAccount).click();
    }

    public void  BillPayLink(){

        driver.findElement(billPay).click();
    }

    public void logOut(){

        driver.findElement(logOut).click();
    }
}
