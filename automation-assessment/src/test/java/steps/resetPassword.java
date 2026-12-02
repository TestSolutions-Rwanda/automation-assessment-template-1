package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static hooks.Hooks.driver;
import static hooks.Hooks.wait;

public class resetPassword {




    @Given("Customer is on the account page")
    public void isOnPage(){

        driver.get("https://askomdch.com/account/");

    }

    @When("Customer clicks on Lost Your Password link")
    public void isClicking(){
        WebElement resetBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".woocommerce-LostPassword lost_password")));
        resetBtn.click();

    }


    @When("Customer enters {string}")
    public void isEntering(String emailOrUsername) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".woocommerce-LostPassword lost_password")));
        field.clear();
        field.sendKeys(emailOrUsername);

    }

    @When("Customer clicks on RESET PASSWORD button")
    public void isEntering(String emailOrUsername) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".woocommerce-LostPassword lost_password")));
        field.clear();
        field.sendKeys(emailOrUsername);

    }


}
