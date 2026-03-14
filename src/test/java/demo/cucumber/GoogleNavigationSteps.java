package demo.cucumber;

import demo.BrowserHelper;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class GoogleNavigationSteps {
    private String title;

    @Given("the browser is ready")
    public void theBrowserIsReady() {
    }

    @When("the user opens Google")
    public void theUserOpensGoogle() {
        title = BrowserHelper.openGoogleAndGetTitle();
    }

    @Then("the page title should contain Google")
    public void thePageTitleShouldContainGoogle() {
        assertTrue(title.contains("Google"));
    }
}
