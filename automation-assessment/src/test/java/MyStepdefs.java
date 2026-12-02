
import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.WebDriver;

public class MyStepdefs {

    WebDriver driver=new WebDriver();
    @Before
    public void setup() {
        driver.manage.maximize();
        System.out.println("Browser initialized for Login Test");
    }

    // Clean up WebDriver after each scenario
    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed after Login Test");
        }
@Given("^I am on homepage$")
public void iAmOnHomepage() {

    public WebDriver driver;
  // Write code here that turns the phrase above into concrete actions
throw new io.cucumber.java.PendingException();
}}
