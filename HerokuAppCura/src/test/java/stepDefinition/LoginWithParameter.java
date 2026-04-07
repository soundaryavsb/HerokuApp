package stepDefinition;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.HomePageObject;
import pageObject.LoginObject;

public class LoginWithParameter {

	WebDriver driver=null;
	LoginObject lb;
	HomePageObject hb;
	Properties prop;
	FileInputStream file;
	@Given("Open a browser parameter")
	public void open_a_browser_parameter() throws IOException {
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);
		prefs.put("profile.password_manager_leak_detection", false);  // Key for breach alerts
		prop=new Properties();
		file=new FileInputStream("src/test/resources/Config/config.properties");
		prop.load(file);
		
		if(prop.getProperty("browser").equalsIgnoreCase("Chrome"))
		{
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);
		driver=new ChromeDriver(options);
		System.setProperty("webdriver.chrome.driver", "./src/test/resources/driver/chromedriver.exe");
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(prop.getProperty("implicitTimeout"))));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Integer.parseInt(prop.getProperty("pageLoadTimeout"))));
		
		lb=new LoginObject(driver);
		hb=new HomePageObject(driver);
	}

	@And("User navigate to the Heroku Cura application parameter")
	public void user_navigate_to_the_heroku_cura_application_parameter() {
		driver.navigate().to(prop.getProperty("url"));
	}

	@When("User enter a valid {string} and {string}")
	public void user_enter_a_valid_and(String User, String Pass) {
		lb.EnterUserName(User);
		lb.EnterPassword(Pass);
	}

	@And("User click a login button parameter")
	public void user_click_a_login_button_parameter() {
		lb.clickLoginButton();
	}

	@Then("User navigate to the Home page parameter")
	public void user_navigate_to_the_home_page_parameter() {
		lb.clickHamburgerMenuIcon();
		System.out.println("Logout: "+driver.getPageSource().contains("Logout"));
		List<WebElement> logout=driver.findElements(hb.getLogout());
		if(logout.size()>0)
		{
			System.out.println("User Login Successfully!");
		}
		else
		{
			System.out.println("User is not Login");
		}
	}
	@After
	public void tearUp()
	{
		driver.quit();
	}
}