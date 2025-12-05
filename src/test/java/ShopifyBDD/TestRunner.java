package ShopifyBDD;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "D:\\Maven\\SeleniumJava\\src\\test\\java\\ShopifyBDD\\createUnpaidOrders.feature",
    glue = "ShopifyBDD",
    plugin = {"pretty", "html:target/cucumber-report.html"},
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
