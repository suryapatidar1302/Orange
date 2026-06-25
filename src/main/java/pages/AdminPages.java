package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPages {
	
	WebDriver driver;
	public AdminPages(WebDriver driver) {
		
		this.driver=driver;
		
	}
	
	By adminMenu = By.xpath("//span[text()='Admin']");
	By adminHeading = By.xpath("//h6[text()='Admin']");
	By username = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
	By search= By.xpath("//button[@type='submit']");
	
	
	
	public void clickAdmin() {
		
		driver.findElement(adminMenu).click();
		
	}
	
	public boolean adminDisplay() {
		return driver.findElement(adminHeading).isDisplayed();
	}
	
	public void enterUsername(String user) {
        driver.findElement(username).sendKeys(user);
    }
	
	 public void clickSearch() {
	        driver.findElement(search).click();
	    }

}
