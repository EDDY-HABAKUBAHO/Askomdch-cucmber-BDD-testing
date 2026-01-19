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

public class RegistrationSteps {

    WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
    JavascriptExecutor js = (JavascriptExecutor) Hooks.driver;

    private String registeredUsername;


    @When("I click on the Account menu")
    public void i_click_on_the_account_menu() {
        WebElement accountMenu = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//a[@class='menu-link'][normalize-space()='Account'])[1]")
                )
        );
        js.executeScript("arguments[0].scrollIntoView(true);", accountMenu);
        accountMenu.click();
    }

    @When("I enter registration details")
    public void i_enter_registration_details(DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);

        registeredUsername = data.get(0).get("username");

        WebElement usernameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@id='reg_username']")
                )
        );
        usernameField.sendKeys(registeredUsername);

        Hooks.driver.findElement(
                By.xpath("//input[@id='reg_email']")
        ).sendKeys(data.get(0).get("email"));

        Hooks.driver.findElement(
                By.xpath("//input[@id='reg_password']")
        ).sendKeys(data.get(0).get("password"));
    }

    @When("I click on the Register button")
    public void i_click_on_the_register_button() {
        WebElement registerButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[normalize-space()='Register']")
                )
        );
        js.executeScript("arguments[0].scrollIntoView(true);", registerButton);
        registerButton.click();
    }

    @Then("I should see a welcome message containing the username")
    public void i_should_see_a_welcome_message_containing_the_username() {
        WebElement welcomeMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//p[contains(text(),'Hello')]")
                )
        );

        Assert.assertTrue(
                "Username not found in welcome message",
                welcomeMessage.getText().contains(registeredUsername)
        );

        System.out.println("Welcome message: " + welcomeMessage.getText());
    }
}

