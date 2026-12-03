
package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static hooks.Hooks.driver;
import static hooks.Hooks.wait;

public class ResetPassword {

    @Given("Customer is on the login page")
    public void isOnLogin() {
        driver.get("https://askomdch.com/account");

        wait.until(ExpectedConditions.urlContains("account"));
    }

    @When("Customer clicks on Lost Your Password link")
    public void isClicking() {

        WebElement clickBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector(".woocommerce-LostPassword a")
                )
        );

        clickBtn.click();
    }

    @When("Customer enters {string}")
    public void isEntering(String emailOrUsername) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("user_login")
                )
        );

        field.clear();
        field.sendKeys(emailOrUsername);
    }

    @When("Customer clicks on RESET PASSWORD button")
    public void isRequesting() {

        WebElement requestBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button.woocommerce-Button")
                )
        );

        requestBtn.click();
    }

    @Then("System displays the message {string}")
    public void isDisplaying(String expectedMessage) {

        WebElement content = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".woocommerce-message")
                )
        );

        String actualMessage = content.getText()
                .replaceAll("\\s+", " ")
                .trim();

        Assert.assertTrue(
                actualMessage.contains(expectedMessage)
        );
    }
}
