package stepDefinition;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

	WebDriver driver=null;
	@Given("Open a browser")
	public void open_a_browser() {
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);
		prefs.put("profile.password_manager_leak_detection", false);  // Key for breach alerts

		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);
		driver=new ChromeDriver(options);
		System.setProperty("webdriver.chrome.driver", "./src/test/resources/driver/chromedriver.exe");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
	}

	@Given("User navigate to the Heroku Cura application")
	public void user_navigate_to_the_heroku_cura_application() {
		driver.navigate().to("https://katalon-demo-cura.herokuapp.com/profile.php#login");
	}

	@When("User enter a valid Username and Password")
	public void user_enter_a_valid_username_and_password() {
		driver.findElement(By.id("txt-username")).sendKeys("John Doe");
		driver.findElement(By.id("txt-password")).sendKeys("ThisIsNotAPassword");
	}

	@When("User click a login button")
	public void user_click_a_login_button() {
		driver.findElement(By.id("btn-login")).click();
	}

	@Then("User navigate to the Home page")
	public void user_navigate_to_the_home_page() throws InterruptedException {

		driver.findElement(By.id("menu-toggle")).click();
		System.out.println("Logout: "+driver.getPageSource().contains("Logout"));
		driver.findElement(By.linkText("Logout")).isDisplayed();
	}
}
