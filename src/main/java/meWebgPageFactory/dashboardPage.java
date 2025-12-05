package meWebgPageFactory;

import java.util.List;

import org.apache.logging.log4j.spi.LoggerRegistry;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Org.SeleniumJava.abstractClass;

public class dashboardPage extends abstractClass {

	WebDriver driver;
	public static ordersPage ordersPage;
	private static final Logger logger = LoggerFactory.getLogger(dashboardPage.class);
	public static unpaidOrders unpiadOrders;
	public static customersPage customersPage;
	public static productsPage productsPage;

	public dashboardPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "#AppFrame .Polaris-Frame__TopBar")
	WebElement topBar;
	@FindBy(id = "AppFrameNav")
	WebElement navFrame;
	@FindBy(css = "._NavContainer_1nom5_15")
	WebElement navContainer;
	@FindBy(xpath = "//nav //div[1] //ul //li //div[@class='Polaris-Navigation__ItemWrapper'] //div //a //span[@class='Polaris-Navigation__Text']")
	List<WebElement> navItems;
	@FindBy(css = ".Polaris-ButtonGroup__Item:nth-child(2)")
	WebElement pageinationForwardButton;
	@FindBy(xpath = "//button[@aria-label='Sort the results']")
	WebElement sortButton;

	public void navElements(String elementName) {
		try {
			logger.info("User Landed on Dashboard and waiting for visiblity of Nav Items"); 
			waitUntillElementVisible(topBar);
			waitUntillListVisible(navItems);
			logger.info("navFrame Visible, looking for required option from navItems");
			Thread.sleep(1500);
			for (WebElement webElement : navItems) {
				if (webElement.getText().equalsIgnoreCase(elementName)) {
					webElement.click();
					logger.info("Clicked on " + elementName + " Option");
					break;
				}
			}
			logger.info("Wait untill pagination locator visible");
			try {
				Thread.sleep(1500);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			
			waitUntillElementClickable(sortButton);
			logger.info(sortButton.getDomProperty("aria-label") + " locator visible");
			ordersPage = new ordersPage(driver);
			unpiadOrders = new unpaidOrders(driver);
			customersPage = new customersPage(driver);
			productsPage = new productsPage(driver);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
