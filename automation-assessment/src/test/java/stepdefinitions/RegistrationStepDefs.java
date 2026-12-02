package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class RegistrationStepDefs {
    WebDriver driver;

    @Given("I'm on the account page")
    public void i_m_on_the_account_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://askomdch.com/account/");
    }

    @When("I type my username {string} in the username field")
    public void i_type_my_username_in_the_username_field(String username) {
        By usernameFld = By.id("reg_username");
        driver.findElement(usernameFld).sendKeys(username);
    }
    @When("I type my email address {string} in the email field")
    public void i_type_my_email_address_in_the_email_field(String email) {
        By emailFld = By.id("reg_email");
        driver.findElement(emailFld).sendKeys(email);
    }

    @When("I type my password {string} in the password field")
    public void i_type_my_password_in_the_password_field(String password) {
        By passwordFld = By.id("reg_password");
        driver.findElement(passwordFld).sendKeys(password);
    }

    @When("I click on register button")
    public void i_click_on_register_button() {
        By registerBtn = By.name("register");
        driver.findElement(registerBtn).click();
    }

    @Then("I should be able to login successfully")
    public void i_should_be_able_to_login_successfully() {

    }

}
