package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BaselineTest extends BaseTest {

    @Test
    public void verifyHomePageTitle() {
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, "Swag Labs", "Page title does not match expected title!");
    }
}