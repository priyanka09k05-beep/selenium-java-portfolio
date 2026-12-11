package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BaseTest {


        private final WebDriver driver;

        private final By registerFName = By.id("customer.firstName");
        private final By registerLName = By.id("customer.lastName");



    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }
}
