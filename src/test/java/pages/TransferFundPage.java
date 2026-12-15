package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TransferFundPage {


    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By amount = By.id("amount");
    private final By fromAccountID = By.id("fromAccountId");
    private final By toAccountID = By.id("toAccountId");
    private final By button = By.cssSelector("input[value='Transfer']");
    private final By resultHeading = By.id("showResult");


    public TransferFundPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }



    public void transferFundAmount(String amt, int fromAcc, int toAcc){

        // Accounts load a moment after the page opens, so wait for them
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("#toAccountId option"), 1));

        driver.findElement(amount).sendKeys(amt);
        new Select(driver.findElement(fromAccountID)).selectByIndex(fromAcc);
        new Select(driver.findElement(toAccountID)).selectByIndex(toAcc);
        driver.findElement(button).click();


    }

    public boolean isTransferComplete() {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(
                resultHeading, "Transfer Complete!"));
    }
}
