package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OpenNewAccountPage {


    private final WebDriver driver;
    private final WebDriverWait wait;

    public OpenNewAccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By accountType = By.id("type");
    private final By existingAccount = By.id("fromAccountId");
    private final By openNewAccountButton = By.cssSelector("[value='Open New Account']");

    private final By openAccountResult = By.id("openAccountResult");
  //  private final By openAccountError = By.id("openAccountError");


    public void OpenNewAccount(int acctype, int accNumber){

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("#fromAccountId option"), 0));

       new Select(driver.findElement(accountType)).selectByIndex(acctype);

        new Select(driver.findElement(existingAccount)).selectByIndex(accNumber);

        driver.findElement(openNewAccountButton).click();

        driver.findElement(openAccountResult);

       // driver.findElement(openAccountError);
    }

    public Boolean isCompleted(){
        return  wait.until(ExpectedConditions.textToBePresentInElementLocated(openAccountResult,"Account Opened!"));
    }


}
