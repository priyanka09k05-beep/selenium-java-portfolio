package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountsOverviewPage {

    private final WebDriver driver;

    private final By transferFunds = By.linkText("Transfer Funds");


    public AccountsOverviewPage(WebDriver driver){

        this.driver = driver;

    }

    public void transferFundsLink(){

        driver.findElement(transferFunds).click();

    }

}
