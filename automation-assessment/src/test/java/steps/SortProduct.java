
package steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

import static hooks.Hooks.driver;
import static hooks.Hooks.wait;

public class SortProduct {

    @Given("Customer is on store page")
    public void isOnPage() {

        driver.get("https://askomdch.com/store");

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.name("orderby")));

        waitForOverlayToDisappear();
    }

    @When("Customer select {string}")
    public void selectValue(String sortValue) {

        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.name("orderby")));

        new Select(dropdown).selectByValue(sortValue);

        waitForOverlayToDisappear();

        wait.until(ExpectedConditions.attributeToBe(
                By.name("orderby"), "value", sortValue));

        wait.until(d -> {
            Object ready = ((JavascriptExecutor) d).executeScript(
                    "return document.readyState");
            return "complete".equals(ready);
        });
    }

    @Then("System displays the product sorted {string} by price")
    public void isDisplayingSorted(String direction) {

        List<WebElement> products = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.cssSelector("ul.products li.product")));

        Assert.assertFalse(
                "No products were displayed on the page",
                products.isEmpty());

        List<Double> prices = new ArrayList<>();

        for (WebElement product : products) {

            List<WebElement> priceEls = product.findElements(
                    By.cssSelector(".woocommerce-Price-amount"));

            if (priceEls.isEmpty()) continue;

            String raw = priceEls.get(priceEls.size() - 1)
                    .getText()
                    .replaceAll("[^0-9.]", "");

            if (raw.isEmpty()) continue;

            try {
                prices.add(Double.parseDouble(raw));
            } catch (NumberFormatException ignored) {
            }
        }

        Assert.assertFalse(
                "Could not read product prices",
                prices.isEmpty());

        boolean ascending = "asc".equalsIgnoreCase(direction);

        for (int i = 1; i < prices.size(); i++) {

            if (ascending) {

                Assert.assertTrue(
                        "Prices are not in ascending order: " + prices,
                        prices.get(i - 1) <= prices.get(i));

            } else {

                Assert.assertTrue(
                        "Prices are not in descending order: " + prices,
                        prices.get(i - 1) >= prices.get(i));
            }
        }

        System.out.println("Product prices: " + prices);

        System.out.println(
                "Sorting verification passed: " + direction);
    }

    private void waitForOverlayToDisappear() {

        wait.until(d -> {

            List<WebElement> overlays = d.findElements(
                    By.cssSelector(
                            ".blockUI, .woocommerce-loading, .loading"));

            if (overlays.isEmpty()) return true;

            for (WebElement overlay : overlays) {

                if (overlay.isDisplayed()) return false;
            }

            return true;
        });
    }
}
