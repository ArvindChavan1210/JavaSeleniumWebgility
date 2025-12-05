package wooCommercePageFactory;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Org.SeleniumJava.abstractClass;
import meWebgPageFactory.loginPage;

public class wooOrdersPage extends abstractClass {

	WebDriver driver;
	private static final Logger logger = LoggerFactory.getLogger(loginPage.class);
	Random random = new Random();

	public wooOrdersPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Add order")
	WebElement addOrder;
	@FindBy(xpath = "//button[@type='submit']")
	WebElement createOrderButton;
	@FindBy(xpath = "//span[text()='Guest']")
	WebElement createCustomerDropdown;
	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown'] //input")
	WebElement customerNameField;

	public void addCustomer() {
		try {

			logger.info("waiting for add order button to be clickable");
			waitUntillElementClickable(addOrder);
			assert addOrder.isEnabled();
			logger.info("add order button is clickable");
			addOrder.click();
			logger.info("clicked on add order button");
			logger.info("waiting for create order button to be clickable");
			waitUntillElementClickable(createOrderButton);
			logger.info("waiting for create customer button to be clickable");
			waitUntillElementClickable(createCustomerDropdown);
			createCustomerDropdown.click();
			logger.info("clicked on create customer button, waiting for visiblity of  enter customer field");
			waitUntillElementVisible(customerNameField);
			logger.info("enter customer field is visible, now sending req customer");
			customerNameField.sendKeys("a");
			Thread.sleep(2000);
			logger.info("Collecting list of customers");
			List<WebElement> customerNames = numberOfElementsMoreThan(
					By.xpath("//ul[@class='select2-results__options']/li"));

			logger.info("selecting random customer from collected customers list");
			customerNames.get(random.nextInt(customerNames.size())).click();
			logger.info("Random customer selected from the list");
			Thread.sleep(500);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@FindBy(xpath = "//p[@class='add-items'] //button[text()='Add item(s)']")
	WebElement addItemButton;
	@FindBy(xpath = "//div[@class='wc-order-data-row wc-order-add-item wc-order-data-row-toggle'] //button")
	List<WebElement> listofAddProductOptions;
	@FindBy(xpath = "//div[@class='wc-backbone-modal-content'] //button[@id='btn-ok']")
	WebElement addButton;
	@FindBy(xpath = "//div[@class='wc-backbone-modal-content'] //span[@class='selection']")
	WebElement addProductModalOption;
	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown'] //input")
	WebElement searchProduct;
	@FindBy(xpath = "//span[@class='select2-results'] //ul //li")
	List<WebElement> listofProducts;
	@FindBy(xpath = "//input[@name='item_qty']")
	WebElement productQty;
	@FindBy(xpath = "//table[@class='woocommerce_order_items']")
	WebElement selectedProductsTable;

	public void addRandomItems(int numberofLineItems, String requiredOption) {
		try {
			for (int i = 0; i < numberofLineItems; i++) {
				logger.info("Waiting for add product(s) button visiblity");
				waitUntillElementClickable(addItemButton);
				logger.info("add product(s) button visible, clicking on it");
				addItemButton.click();
				logger.info("clicked on add product(s) button, waiting for visiblity of add product options list");
				waitUntillListVisible(listofAddProductOptions);
				logger.info("add product options are visible, clicking on " + requiredOption);
				for (WebElement element : listofAddProductOptions) {
					if (element.getText().strip().contentEquals(requiredOption)) {
						element.click();
						break;
					}
				}
				logger.info("Waiting for add product popup & addButton to be clickable");
				waitUntillElementClickable(addButton);
				logger.info("add product modal option is visible, clicking on it");
				addProductModalOption.click();
				logger.info("Searching random product");
				searchProduct.sendKeys("tes");
				Thread.sleep(2000);
				listofProducts.get(random.nextInt(listofProducts.size())).click();
				logger.info("Random product slected, setting random quantity");
				productQty.sendKeys(String.valueOf(random.nextInt(2, 5)));
				logger.info("Random quantity entered, clicking on add button");
				addButton.click();
				logger.info("add button clicked, Waiting for Table to visible");
				waitUntillElementVisible(selectedProductsTable);
				JavascriptExecutor executor = (JavascriptExecutor) driver;
				executor.executeScript("scrollBy(0,-1500)");
				createOrderButton.click();
				Thread.sleep(500);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
