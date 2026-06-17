package StepDefination2;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TestCaseDesign2 {
	@When("Enter invalid username and valid password")
	public void enter_invalid_username_and_valid_password() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("Verify error message is displayed")
	public void verify_error_message_is_displayed() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("Verify error message text is {string}")
	public void verify_error_message_text_is(String string) {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

}
