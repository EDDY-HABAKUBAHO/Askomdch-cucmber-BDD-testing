package Steps;

import Hook.Hooks;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddToCartSteps {

    WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
    JavascriptExecutor js = (JavascriptExecutor) Hooks.driver;

    @When("the user clicks on \"Shop Now\"")
    public void click_shop_now() {
        WebElement shopNow = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[@class='wp-block-button__link']")
                )
        );
        js.executeScript("arguments[0].scrollIntoView(true);", shopNow);
        shopNow.click();
    }

    @When("the user adds the first product to the cart")
    public void add_first_product_to_cart() {
        WebElement addToCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(@aria-label,'Add')]")
                )
        );
        js.executeScript("arguments[0].scrollIntoView(true);", addToCartBtn);
        addToCartBtn.click();
    }

    @When("the user clicks on \"View Cart\"")
    public void click_view_cart() {
        WebElement viewCart = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("View cart")
                )
        );
        viewCart.click();
    }

    @Then("the product name should be visible in the cart")
    public void verify_product_in_cart() {
        WebElement productName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".cart_item .product-name a")
                )
        );

        Assert.assertTrue("Product is not visible in the cart", productName.isDisplayed());
        System.out.println("Product in cart: " + productName.getText());
    }
}
