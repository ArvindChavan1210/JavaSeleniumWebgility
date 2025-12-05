package ShopifyBDD;

import org.openqa.selenium.WebDriver;

import Org.SeleniumJava.newBaseClass;
import Org.SeleniumJava.readYaml;
import io.cucumber.java.en.Given;

public class stepDefinations extends newBaseClass {
	
	WebDriver driver;
	
	@Given("open {string} browser and open {string} admin store")
	public void openBrowser(String browserName, String storeURL) {
		driver.get(readYaml.readData(storeURL).get("url").toString());
	
	}

	@Given("user logged in to shopify with {string}")
	public void user_logged_in_to_shopify_with(String string) {

	}
}
