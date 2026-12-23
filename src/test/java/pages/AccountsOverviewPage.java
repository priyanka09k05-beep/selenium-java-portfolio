package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountsOverviewPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By transferFunds = By.linkText("Transfer Funds");
    private final By openNewAccount = By.linkText("Open New Account");
    private final By billPay = By.linkText("Bill Pay");
    private final By logOut = By.linkText("Log Out");

    public AccountsOverviewPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Finds the element fresh and clicks it; if it goes stale, tries again (up to 10 seconds)
    private void safeClick(By locator) {
        wait.ignoring(StaleElementReferenceException.class)
                .until(d -> {
                    d.findElement(locator).click();
                    return true;
                });
    }

    public void transferFundsLink() {
        safeClick(transferFunds);
    }

    public void openNewAccountLink() {
        safeClick(openNewAccount);
    }

    public void BillPayLink() {
        safeClick(billPay);
    }

    public void logOut() {
        safeClick(logOut);
    }
}