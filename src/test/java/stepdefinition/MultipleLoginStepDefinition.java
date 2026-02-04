package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class MultipleLoginStepDefinition {

	WebDriver driver;
	
	@Given("user opens application as")
	public void user_opens_application() {
			
		System.out.println("LOG: INOF- starting the browser");
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://freelance-learn-automation.vercel.app/login");
	}
	@When("user enters username as {string}")
	public void user_enters_username_as(String username) {
		System.out.println("LOG: INOF- username entered");
		driver.findElement(By.xpath("//input[@id='email1']")).sendKeys(username);
	}

	@When("user enter password as {string}")
	public void user_enter_password_as(String password) {
		System.out.println("LOG: INOF- password entered");
		driver.findElement(By.xpath("//input[@id='password1']")).sendKeys(password);
	}

	@Then("user should see message {string}")
	public void user_should_see_message(String message) {
		
		String errormessage=driver.findElement(By.xpath("//h2[@class='errorMessage']")).getText();
		Assert.assertEquals(errormessage,"Something went wrong","errror message is not matching when wronguser credentials entered");
		
	}


}
