package base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.v151.media.model.Timestamp;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import pages.AccountsOverviewPage;
import pages.LoginPage;
import pages.OpenNewAccountPage;
import pages.RegisterPage;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class BaseTest {

    protected WebDriver driver;

    // Shared by every test in the run
    protected static String username ;
    protected static String password = "Pass1234";

    @BeforeSuite(alwaysRun = true)
    public void createTestUser(){

        username = "user"+System.currentTimeMillis();
       WebDriver setupDriver = createDriver();
        try{
            // 1. Register a brand-new user (ParaBank logs them in automatically)
            LoginPage loginPage = new LoginPage(setupDriver);
            loginPage.open();
            loginPage.registerLink();

            RegisterPage registerPage = new RegisterPage(setupDriver);
            registerPage.registerNewUser("pri","kha","23 ertt","Bram","Onta",
                    "i6y u7u","3445555553","345",username, password,password);

           if(!registerPage.isRegistered()){
                throw new IllegalStateException("Could Not register Test User"+ username);
           }
            // 2. Give them a second account, so transfers have somewhere to go
                new AccountsOverviewPage(setupDriver).openNewAccountLink();
            OpenNewAccountPage openNewAccountPage = new OpenNewAccountPage(setupDriver);
            openNewAccountPage.OpenNewAccount(1,0);

            if(!openNewAccountPage.isCompleted()){
                throw new IllegalStateException("Could not open new account"+username);

            }
            System.out.println("User Test created");


        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
        finally {
            setupDriver.quit();
        }


    }

    protected static WebDriver createDriver() {
        String headless = System.getProperty("headless", Config.get("headless"));

        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(headless)) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        return new ChromeDriver(options);
    }

    @BeforeMethod
    public void setUp() {
        driver = createDriver();
        driver.manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

       if (driver!=null){
           if(result.getStatus()==ITestResult.FAILURE){
               takeScreenShot(result.getName());

           }
           driver.quit();
       }
    }

    private void takeScreenShot(String testName) {

        try {
            File screenShot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            Path destination = Paths.get("target","screenshot",testName + "-" + System.currentTimeMillis(),".png");

            Files.createDirectories(destination.getParent());
            Files.copy(screenShot.toPath(),destination);
            System.out.println("ScreenShot Saved"+ destination.toAbsolutePath());

        }
        catch(Exception e){


            System.out.println("Could not save screenshot"+e.getMessage());
        }

    }
}