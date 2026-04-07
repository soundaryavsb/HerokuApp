package pageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginObject {

	@FindBy(id = "txt-username")
	private	WebElement UserTextBox; 

	@FindBy(id = "txt-password")
	private WebElement UserPasswordBox;
	
	@FindBy(id = "btn-login")
	private WebElement LoginButton;
	
	@FindBy(id = "menu-toggle")
	private WebElement hamburgerMenuIcon;
	
	public void EnterUserName(String UserName)
	{
		UserTextBox.sendKeys(UserName);
	}
	public void EnterPassword(String Password) {
		UserPasswordBox.sendKeys(Password);
	}
	
	public void clickLoginButton() {
		LoginButton.click();
	}
	public void clickHamburgerMenuIcon() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(hamburgerMenuIcon)).click();
//		hamburgerMenuIcon.click();
	}
	WebDriver driver;
	public LoginObject(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(this.driver, this);
	}
}
