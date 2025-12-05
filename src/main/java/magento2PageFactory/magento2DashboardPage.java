package magento2PageFactory;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Org.SeleniumJava.abstractClass;

public class magento2DashboardPage extends abstractClass{

	WebDriver driver;
	private static final Logger logger = LoggerFactory.getLogger(magento2DashboardPage.class);
	public static magento2OrdersPage ordersPage;
	
	public magento2DashboardPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(css=".admin__menu ul li[aria-haspopup=\"true\"]")
	List<WebElement> nav_items;
	
	public void selectDashboardElement(String menu,String subMenuItem) {
		logger.info("Waiting until nav_items visible");
		waitUntillListVisible(nav_items);
		logger.info("nav_items are visible, selecting "+menu+" option from the list");
		for (WebElement element : nav_items) {
			logger.info("Menu iterated upto "+element.getText().strip());
			if (element.getText().strip().equalsIgnoreCase(menu)) {
				element.click();
				break;
			}
		}
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		logger.info("Waiting for sub menu items visiblity");
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//div[@aria-labelledby='menu-magento-" + menu + "-" + menu + "']")));
		List<WebElement> sub_menuItems = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//div[@aria-labelledby='menu-magento-" + menu + "-" + menu + "'] //ul //li //a //span")));
		logger.info("submenu items list is visible selecting "+subMenuItem+" from the list");
		for (WebElement element : sub_menuItems) {
			logger.info("Submenu items list iterated upto :"+element.getText().strip());
			if (element.getText().equalsIgnoreCase(subMenuItem)) {
				element.click();
				break;
			}
		}
		try {
			Thread.sleep(500);
		}catch(Exception e) {
			logger.error(e.getMessage(),e);
		}
		ordersPage=new magento2OrdersPage(driver);
	}
}
