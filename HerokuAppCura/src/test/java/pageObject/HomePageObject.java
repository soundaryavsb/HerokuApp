package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class HomePageObject {
	
	WebDriver driver;
	public HomePageObject(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(this.driver, this);
	}
	
	private By Logout=By.linkText("Logout");
	public By getLogout() {
		return Logout;
	}
}
