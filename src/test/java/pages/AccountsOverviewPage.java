package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class AccountsOverviewPage {

    WebDriver driver;

    private final By transferFunds = By.linkText("Transfer Funds");

    private final By amount = By.id("amount");
    private final By fromAccountID = By.id("fromAccountId");
    private final By toAccountID = By.id("toAccountId");
    private final By button = By.cssSelector("input[value='Transfer']");
    private final By result = By.id("showResult");


    public AccountsOverviewPage(WebDriver driver){

        this.driver = driver;

    }

    public void transferFundsLink(){

        driver.findElement(transferFunds).click();

    }

    public String transferFundAmount(String amt, String fromAcc, String toAcc){

        driver.findElement(amount).sendKeys(amt);
        driver.findElement(fromAccountID).sendKeys(fromAcc);
        driver.findElement(toAccountID).sendKeys(toAcc);
        driver.findElement(button).click();
       return  driver.findElement(result).getText();


    }
}
