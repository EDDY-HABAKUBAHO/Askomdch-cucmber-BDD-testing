package Steps;

import Hook.Hooks;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;

import java.util.Objects;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class HomepageSteps {

    @Given("I am on the homepage")
    public void i_am_on_the_homepage() {

    }

    @Then("the homepage should be displayed")
    public void homepage_should_be_displayed() {
        assertTrue(Hooks.driver.getTitle().length() > 0);
    }

    @When("I click on Shop Now")
    public void i_click_on_shop_now() {
        Hooks.driver.findElement(By.xpath("//a[@class='wp-block-button__link']")).click();
    }

    @Then("I should see product listings")
    public void i_should_see_product_listings() {
        assertTrue(Objects.requireNonNull(Hooks.driver.getPageSource()).contains("Shop"));
    }
}
