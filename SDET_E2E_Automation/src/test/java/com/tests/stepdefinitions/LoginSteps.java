package com.tests.stepdefinitions;

import com.tests.hooks.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {

    private TestContext context;

    public LoginSteps(TestContext context) {
        this.context = context;
    }

    @Given("I am on login page")
    public void launchLoginPageURL() {
        // Hooks already navigates to baseUrl
    }

    @When("^I login with (valid|invalid) credentials \"([^\"]*)\" and \"([^\"]*)\"$")
    public void loginWithValidOrInvalidCredentials(String type, String user, String pass) {
        context.getLoginPage()
                .enterUsername(user)
                .enterPassword(pass)
                .clickOnLoginButton();
    }

    @Then("I should see the message {string}")
    public void verifyMessage(String expectedMessage) {
        String actualMessage = context.getLoginPage().getMessage();
        Assert.assertEquals(actualMessage, expectedMessage, "Verification failed: Expected error message did not match actual message.");
    }

}
