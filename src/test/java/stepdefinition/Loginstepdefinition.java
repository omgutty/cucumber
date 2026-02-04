package stepdefinition;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Loginstepdefinition {

	WebDriver driver ;
	
	@Given("user opens application")
	public void user_opens_application() {
			
		System.out.println("LOG: INOF- starting the browser");
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://freelance-learn-automation.vercel.app/login");
	}

	@When("user enters username {string}")
	public void user_enters_username_admin_email_com(String string) {
		System.out.println("LOG: INOF- username entered");
		driver.findElement(By.xpath("//input[@id='email1']")).sendKeys(string);
	}

	@When("user enter password {string}")
	public void user_enter_password(String string) {
		System.out.println("LOG: INOF- password entered");
		driver.findElement(By.xpath("//input[@id='password1']")).sendKeys(string);
	}

	@When("user clicks on login button")
	public void user_clicks_on_login_button() {
		System.out.println("LOG: INOF- clicking on sign in button");
		driver.findElement(By.xpath("//button[normalize-space()='Sign in']")).click();
	}

	@Then("user should be navigated to the dashboard page")
	public void user_should_be_navigated_to_the_dashboard_page() {
		//capture the test after login and verify text contains, welcome.
		driver.quit();
	}

}
