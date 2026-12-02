package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class filterStep {
    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @After
    public void end() {
        if (driver != null) {
            driver.quit();
        }
    }
    @Given("the customer is on the store page")
    public void theCustomerIsOnTheStorePage() {
        driver.get("https://askomdch.com/store/");
    }

    @When("customer select the category {string} in the dropdown")
    public void customerSelectTheCategoryInTheDropdown(String category) {
        WebElement productCategory = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("product_cat"))
        );
        productCategory.click();
        if (category.equals("Accessories")) {
            ExpectedConditions.visibilityOfElementLocated(By.id("selected2-product_cat-container"))
        }
    }

    @Then("customer should see the products related to {string} in the results")
    public void customerShouldSeeTheProductsRelatedToInTheResults(String product) {

    }
}
