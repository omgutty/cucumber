package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegistrationStepdefinition {

@When("user clicks on new user link")
public void user_clicks_on_new_user_link() {
    System.out.println("user is navigate to sign up page ");
}

@When("user enters name {string}")
public void user_enters_name(String string) {
    System.out.println("user enter the username "+string);
}

@When("user enters email {string}")
public void user_enters_email(String string) {
	 System.out.println("user enter the email "+string);
}

@When("user enters password {string}")
public void user_enters_password(String string) {
	 System.out.println("user enter the password "+string);
}

@When("user selects interest as {string}")
public void user_selects_interest_as(String string) {
	 System.out.println("user seelct the intrest "+string);
}

@When("user selects gender as {string}")
public void user_selects_gender_as(String string) {
	 System.out.println("user select the gender"+string);
}

@When("user selects state as {string}")
public void user_selects_state_as(String string) {
	 System.out.println("user select the state"+string);
}

@When("user selects hobbies as {string}")
public void user_selects_hobbies_as(String string) {
	 System.out.println("user select the hobbie"+string);
}

@When("user clicks on signup button")
public void user_clicks_on_signup_button() {
    System.out.println("user clicked on sigup button");
}

@Then("user should be registered successfully message")
public void user_should_be_registered_successfully_message() {
    System.out.println("user successfully registered ");
}



}
