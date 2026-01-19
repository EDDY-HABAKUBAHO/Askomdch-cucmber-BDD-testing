package Steps;

import Hook.Hooks;
import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class LoginSteps {

    WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
    JavascriptExecutor js = (JavascriptExecutor) Hooks.driver;

    private String loggedInUsername;

    @When("I enter login details")
    public void i_enter_login_details(DataTable dataTable) {

        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);

        loggedInUsername = data.get(0).get("username");

        WebElement usernameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@id='username']")
                )
        );
        usernameField.sendKeys(loggedInUsername);

        WebElement passwordField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@id='password']")
                )
        );
        passwordField.sendKeys(data.get(0).get("password"));
    }

    @When("I click on the Login button")
    public void i_click_on_the_login_button() {
        WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[normalize-space()='Log in']")
                )
        );
        loginButton.click();
    }
    @Then("I should see a welcome message containing the username in the login")
    public void i_should_see_a_welcome_message_containing_the_usernameInThelogin() {
        WebElement welcomeMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//p[contains(text(),'Hello')]")
                )
        );

        Assert.assertTrue(
                "Username not found in welcome message",
                welcomeMessage.getText().contains(loggedInUsername)
        );

        System.out.println("Welcome message: " + welcomeMessage.getText());
    }

}
