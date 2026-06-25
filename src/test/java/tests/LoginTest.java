package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void login() {
    	
    	LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "Admin",
                "admin123");
        
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("dashboard"));
    }
}
