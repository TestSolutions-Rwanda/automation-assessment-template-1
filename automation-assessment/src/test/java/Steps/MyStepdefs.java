package Steps;


import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyStepdefs {

    WebDriver driver;

    @Given ("Customer is on Store page")
     public void storePage(){

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://askomdch.com/store/");

    }


    @When ("Customer enters {string} in search field")
    public void customerEntersInSearchField(String product_name) {

        driver.findElement(By.cssSelector(input[type="search"])).sendKeys(product_name);
    }

    @When ("Customer clicks on SEARCH button")
    public void SearchButton(){
        driver.findElement("button[value='Search']").click();

    }
    @Then ("The System displays an error {string}")
    public void message(){

        String expectedMessage = "";
        String actualMessage = driver.findElement(".woocommerce-info.woocommerce-no-products-found").getText();

        Assert.assertEquals(expectedMessage , actualMessage);


    }

}

