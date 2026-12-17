package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

        private final WebDriver driver;

        private final By usernameField = By.name("username");
        private final By passwordField = By.name("password");
        private final By loginButton = By.cssSelector("input[value='Log In']");
        private final By errorMessage = By.cssSelector("#rightPanel .error");

        private final By register = By.linkText("Register");
        private final By forgotLoginInfo = By.linkText("Forgot login info?");


    public LoginPage(WebDriver driver) {
            this.driver = driver;
        }

        public void open() {
            driver.get("https://parabank.parasoft.com/parabank/index.htm");
        }

        public void login(String username, String password) {
            driver.findElement(usernameField).sendKeys(username);
            driver.findElement(passwordField).sendKeys(password);
            driver.findElement(loginButton).click();
        }

      //  public String getErrorMessage() {
//            return driver.findElement(errorMessage).getText();
//        }

    public String getErrorMessage() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(errorMessage))
                .getText();
    }
    public void registerLink(){
        driver.findElement(register).click();
    }

    public void forgotLoginInfoLink(){
        driver.findElement(forgotLoginInfo).click();
    }

}
