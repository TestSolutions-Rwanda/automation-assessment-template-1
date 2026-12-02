package steps;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class LoginSteps {

    public WebDriver driver;

    @Before
    public void Start(){
        driver = new ChromeDriver();
        driver.get("https://askomdch.com/");
    }


    @Given("Customer is on {string} page")
    public void customerIsOnPage(String page) {
        driver.findElement(By.linkText(page)).click();
    }

    @When("Customer enters {string} in username field")
    public void customerEntersInUsernameField(String username) {
        driver.findElement(By.id("username")).sendKeys(username);
    }

    @And("Customer enters {string} in password field")
    public void customerEntersInPasswordField(String password) {
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @And("Customer clicks the {string} button")
    public void customerClicksTheButton(String button) {
        driver.findElement(By.name("login")).click();
    }

    @Then("system should display the error {}")
    public void systemShouldDisplayTheError(String message) {
        String actual = driver.findElement(By.className("woocommerce-error")).getText();
        assertEquals(message,actual);
    }

    @And("Customer stays on the {string} page")
    public void customerStaysOnThePage(String page) {

    }
}
