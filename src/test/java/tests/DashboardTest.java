package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;

public class DashboardTest extends BaseTest {
	
	@Test
	public void verifyDashboardPage() {
	
	LoginPage loginp = new LoginPage(driver);

    loginp.login(
            "Admin",
            "admin123");
    
    DashboardPage db = new DashboardPage(driver);
    Assert.assertTrue(db.isDashboardDisplay());

}
}