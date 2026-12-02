package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.junit.Assert;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class searchProductStepDefs {
    private static WebDriver driver;
    private static WebDriverWait wait;
    private final String url="https://askomdch.com/";

    @Before
    public void Setup(){
        WebDriver webDriver=new ChromeDriver();
        webDriver.manage().window().maximize();
        driver=webDriver;
    }

    @After
    public void tear(){
        driver.quit();
    }


    @Given("Customer is on the Store Page")
    public void customer_is_on_the_store_page() {
        String storePageEndpoint="store";
        driver.get(url+storePageEndpoint);


    }
    @When("Customer enters the {string} in the search field")
    public void customer_enters_the_in_the_search_field(String product) {

    }
    @When("Customer clicks the {string} Button")
    public void customer_clicks_the_button(String string) {

    }
    @Then("Customer sees the {string} on product description page")
    public void customer_sees_the_on_product_description_page(String string) {
    }




}
