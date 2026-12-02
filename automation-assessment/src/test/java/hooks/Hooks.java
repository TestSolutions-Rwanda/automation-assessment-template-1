package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Hooks {

   public static WebDriver driver;
  public static  WebDriverWait wait;

    public void openBrowser(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void closeBrowser(){
        if(driver != null){

            driver.quit();
            driver = null;
        }
    }
}
