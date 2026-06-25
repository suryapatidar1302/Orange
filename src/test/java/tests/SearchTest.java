package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.AdminPages;
import pages.LoginPage;

public class SearchTest extends BaseTest{
	
	@Test
	public void search() {
		
		LoginPage ln = new LoginPage(driver);
		ln.login("Admin","admin123");
		
		AdminPages a = new AdminPages(driver);
		a.clickAdmin();
		
		a.enterUsername("Admin");
		a.clickSearch();
		
	}
	

}
