package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {


        private final WebDriver driver;
        private final WebDriverWait wait;
        private final By registerFName = By.id("customer.firstName");
        private final By registerLName = By.id("customer.lastName");
        private final By registerLAddress = By.id("customer.address.street");
        private final By registerLCity = By.id("customer.address.city");
        private final By registerLState = By.id("customer.address.state");
        private final By registerLZipCode = By.id("customer.address.zipCode");
        private final By registerPhone = By.id("customer.phoneNumber");
        private final By registerSSN = By.id("customer.ssn");
        private final By registerUsername = By.id("customer.username");
        private final By registerPassword = By.id("customer.password");
        private final By registerConfirmPassword = By.id("repeatedPassword");
        private final By registerButton = By.cssSelector("input[value='Register']");
        private final By registerSuccessMessage = By.cssSelector("#rightPanel p");
        private final By registerConfirmPasswordError = By.id("repeatedPassword.errors");
        private final By registerUsernameExist = By.id("customer.username.errors");

    public RegisterPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void registerNewUser(String rFName,String rLName,String rAddress,String rCity,String rState,String rZipcode,
                                String rPhone,String rSSN,String rUsername,String rPAssword,String rConfirmPassword){


        driver.findElement(registerFName).sendKeys(rFName);
        driver.findElement(registerLName).sendKeys(rLName);
        driver.findElement(registerLAddress).sendKeys(rAddress);
        driver.findElement(registerLCity).sendKeys(rCity);
        driver.findElement(registerLState).sendKeys(rState);
        driver.findElement(registerLZipCode).sendKeys(rZipcode);
        driver.findElement(registerPhone).sendKeys(rPhone);
        driver.findElement(registerSSN).sendKeys(rSSN);
        driver.findElement(registerUsername).sendKeys(rUsername);
        driver.findElement(registerPassword).sendKeys(rPAssword);
        driver.findElement(registerConfirmPassword).sendKeys(rConfirmPassword);
        driver.findElement(registerButton).click();

    }
    public boolean isRegistered(){
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(
                registerSuccessMessage, "Your account was created successfully"));

    }

    private String waitForVisibleText(By locator) {
        return wait.ignoring(StaleElementReferenceException.class)
                .until(d -> {
                    WebElement element = d.findElement(locator);
                    return element.isDisplayed() ? element.getText() : null;
                });
    }

    public  String getConfirmPasswordCorrect(){

       return waitForVisibleText(registerConfirmPasswordError);
    }

    public String getRegisterUsernameExist() {
        return waitForVisibleText(registerUsernameExist);
    }
}
