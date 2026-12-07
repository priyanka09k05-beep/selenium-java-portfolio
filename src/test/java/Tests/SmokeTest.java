package Tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SmokeTest extends BaseTest {

    @Test
    public void paraBankHomePageOpens(){


            driver.get("https://parabank.parasoft.com/parabank/index.htm");
        String title = driver.getTitle();
        Assert.assertTrue(title != null && title.contains("ParaBank"), "Unexpected page title: " + title);
    }


}
