package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AdminPages;
import pages.LoginPage;

public class AdminTest extends BaseTest{
	
	
	@Test
	public void verifyAdmin() {
		
		LoginPage loginp = new LoginPage(driver);
		loginp.login("Admin","admin123");
		
		AdminPages admin = new AdminPages(driver);
		admin.clickAdmin();
		
		Assert.assertTrue(admin.adminDisplay());
		
	}

}
