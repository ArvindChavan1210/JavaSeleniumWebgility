package wooCommercePageFactory;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Org.SeleniumJava.abstractClass;
import meWebgPageFactory.loginPage;

public class wooDashboardPage extends abstractClass {
	WebDriver driver;
	private static final Logger logger = LoggerFactory.getLogger(loginPage.class);
	public static wooOrdersPage wooOrderCreation;
	public static wooProductspage wooProductspage;

	public wooDashboardPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='wp-menu-name']")
	List<WebElement> menuList;

	public void clickRequriedDashboardElement(String requiredElementName, String requiredOption) {
		try {

			logger.info("Searching for required dashboard element ");
			waitUntillListVisible(menuList);
			for (WebElement element : menuList) {
				if (element.getText().equalsIgnoreCase(requiredElementName)) {
					element.click();
					break;
				}
			}

			logger.info(requiredElementName + " is selected from menu options");
			driver.findElement(By.xpath("//a[contains(normalize-space(.), '" + requiredOption + "')]")).click();
			logger.info(requiredOption + " is selected from " + requiredElementName + " options");
			Thread.sleep(500);
			wooOrderCreation = new wooOrdersPage(driver);
			wooProductspage = new wooProductspage(driver);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
