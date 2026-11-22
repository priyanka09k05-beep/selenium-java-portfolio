package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SmokeTest {

    @Test
    public void paraBankHomePageOpens(){

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://parabank.parasoft.com/parabank/index.htm");
            Assert.assertTrue(driver.getTitle().contains("ParaBank"));
        }
        catch(Exception e){
                System.out.println(e);
            }

        finally {
            driver.quit();
        }
    }


}
