package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(glue="stepDefinitions",features="src/test/resources/features/search_products.feature")
public class SearchProductTest {
}
