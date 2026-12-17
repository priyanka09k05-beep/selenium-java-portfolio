package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class BillPayPage {

    private final WebDriver driver;
    private final WebDriverWait wait;


    public BillPayPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By payeeName = By.name("payee.name");
    private final By address = By.name("payee.address.street");
    private final By city = By.name("payee.address.city");
    private final By state = By.name("payee.address.state");
    private final By zipcode = By.name("payee.address.zipCode");
    private final By phoneNumber = By.name("payee.phoneNumber");
    private final By account = By.name("payee.accountNumber");
    private final By verifyAccount = By.name("verifyAccount");
    private final By amount = By.name("amount");
    private final By fromAccount = By.name("fromAccountId");
    private final By sendPayment = By.cssSelector("input[value='Send Payment']");
    private final By result = By.cssSelector("#billpayResult h1");
    private final By errorAccount = By.id("validationModel-account-invalid");
    private final By errorVerifyAccount = By.id("validationModel-verifyAccount-mismatch");
    private final By errorAmount = By.id("validationModel-amount-invalid");


    public void payBill(String pName, String pAddress,String pCity, String pstate,String pZipcode,
                        String pPhnNum,String pAccount, String pVerifyAcc,String pAmount, int pFromAcc){


        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("select[name='fromAccountId'] option"), 1));

        driver.findElement(payeeName).sendKeys(pName);
        driver.findElement(address).sendKeys(pAddress);
        driver.findElement(city).sendKeys(pCity);
        driver.findElement(state).sendKeys(pstate);
        driver.findElement(zipcode).sendKeys(pZipcode);
        driver.findElement(phoneNumber).sendKeys(pPhnNum);
        driver.findElement(account).sendKeys(pAccount);
        driver.findElement(verifyAccount).sendKeys(pVerifyAcc);
        driver.findElement(amount).sendKeys(pAmount);
        new Select(driver.findElement(fromAccount)).selectByIndex(pFromAcc);
        driver.findElement(sendPayment).click();



    }


    public boolean isBillPaymentComplete(){

        return wait.until(ExpectedConditions.textToBePresentInElementLocated(result,"Bill Payment Complete"));


    }

    private String waitForVisibleText(By locator) {
        return wait.ignoring(StaleElementReferenceException.class)
                .until(d -> {
                    WebElement element = d.findElement(locator);
                    return element.isDisplayed() ? element.getText() : null;
                });
    }
    public String getAccountAccurate(){

        return waitForVisibleText(errorAccount);
    }


    public String getVerifyAccountAccurate(){

        return waitForVisibleText(errorVerifyAccount);
    }

    public String getAmountAccurate(){

        return waitForVisibleText(errorAmount);
    }

}
