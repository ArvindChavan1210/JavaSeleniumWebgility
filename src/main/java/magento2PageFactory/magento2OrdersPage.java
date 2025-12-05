package magento2PageFactory;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Org.SeleniumJava.abstractClass;

public class magento2OrdersPage extends abstractClass {

	WebDriver driver;
	private static final Logger logger = LoggerFactory.getLogger(magento2OrdersPage.class);
	Random random = new Random();

	public magento2OrdersPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "add")
	WebElement create_orderButton;
	@FindBy(id = "sales_order_create_customer_grid_filter_email")
	WebElement emailField;
	@FindBy(xpath = "//div[@class='loading-mask'] //div")
	WebElement loadingSpinner;
	@FindBy(xpath = "//td[@class=' col-name  ']")
	WebElement customerFromList;
	@FindBy(id = "store_1")
	WebElement mainStore;
	@FindBy(id = "add_products")
	WebElement add_productButton;
	@FindBy(xpath = "//td[@class=' col-sku                                        ']")
	List<WebElement> list_sku;
	@FindBy(xpath = "//td[@class=' col-qty                                        ']")
	List<WebElement> quantity_box;
	@FindBy(xpath = "//button[@onclick='order.productGridAddSelected()']")
	WebElement addSelectedProduct;
	@FindBy(xpath = "//div[@id='order-billing_method_form'] //dl //dt //input[@id='p_method_cashondelivery']")
	WebElement cashOnDelivery;
	@FindBy(linkText = "Get shipping methods and rates")
	WebElement getShippingMethods;
	@FindBy(xpath = "//div[@id='shipping-method-overlay'] //span")
	WebElement shippingMethodOverlay;
	@FindBy(id = "order-shipping-method-choose")
	WebElement shippingContainer;
	@FindBy(xpath = "//div[@id='order-shipping-method-choose']//li[contains(@class,'admin__field-option')]")
	List<WebElement> shippingMethods;
	@FindBy(xpath = "//div[@class='admin__field admin__field-option field-email-order-confirmation']")
	WebElement sendConfirmationButton;
	@FindBy(xpath = "//div[@class='admin__field-control'] //textarea[@id='order-comment']")
	WebElement order_comments;
	@FindBy(xpath="(//button //span[text()='Submit Order'])[2]")
	WebElement submittButton;
	@FindBy(xpath="//div[@class='message message-success success']")
	WebElement sucessMessage;
	

	public void randomOrder(String customerMail, int lineItemsReq) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		logger.info("Waiting for visiblity of create order button");
		waitUntillElementClickable(create_orderButton);
		logger.info("Clicking on create order button");
		create_orderButton.click();
		logger.info("Waiting for email field visiblity");
		waitUntillElementVisible(emailField);
		logger.info("Email field visible entering :" + customerMail);
		emailField.clear();
		emailField.sendKeys(customerMail);
		logger.info("Pressing Enter key");
		performAction().sendKeys(emailField, Keys.ENTER).build().perform();
		logger.info("Waiting for loading spinner dissapear");
		waitUntillElementDissapear(loadingSpinner);
		logger.info("Loading spinner disappear, selecting displayed customer");
		waitUntillElementClickable(customerFromList);
		customerFromList.click();
		logger.info("Waiting for loading spinner dissapear");
		waitUntillElementDissapear(loadingSpinner);
		waitUntillElementClickable(mainStore);
		logger.info("Selecting default / main store from the list");
		mainStore.click();
		logger.info("Waiting for loading spinner dissapear");
		waitUntillElementDissapear(loadingSpinner);
		logger.info("Waiting for add product button clickable");
		waitUntillElementClickable(add_productButton);
		logger.info("add product button clicked");
		for (int i = 0; i < lineItemsReq; i++) {
			add_productButton.click();

			int randomNum = random.nextInt(list_sku.size()) + 1;
			if (list_sku.size() == quantity_box.size() && !list_sku.isEmpty()) {
				System.out.println(randomNum + " First");
				logger.info("Selecting " + randomNum + " product from List");
				list_sku.get(randomNum - 1).click();

				try {
					Thread.sleep(300);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}

				System.out.println(randomNum + " Second");
			}
			logger.info("Entering quantity for " + randomNum + " product from List");
			WebElement qtyInput = driver
					.findElement(By.xpath("(//table[@id='sales_order_create_search_grid_table']//tbody//tr)["
							+ randomNum + "]//td[contains(@class,'col-qty')]//input"));
			qtyInput.clear();
			qtyInput.sendKeys(String.valueOf(random.nextInt(2, 6)));
			logger.info("Quantity Entered, waiting for add Selected product button to be clickable");
			waitUntillElementClickable(addSelectedProduct);
			addSelectedProduct.click();
			logger.info("add selected product button clicked, waiting for add product button");
			waitUntillElementClickable(add_productButton);
		}
		waitUntillElementVisible(cashOnDelivery);
		logger.info("Selecting cash on delivery payment method");
		cashOnDelivery.click();
		logger.info("Waiting for loading spinner dissapear");
		waitUntillElementDissapear(loadingSpinner);
		try {
			Thread.sleep(500);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (shippingMethodOverlay.isDisplayed() && (getShippingMethods == null || !getShippingMethods.isDisplayed())) {
			logger.info("Shipping Overlay Text: " + shippingMethodOverlay.getText());
		} else {
			logger.info("clcking on shipping methods link");
			getShippingMethods.click();
			logger.info("Waiting for visibility of methods list");
			waitUntillElementVisible(shippingContainer);
			logger.info("Methods list visible, slecting random method from list");
			List<WebElement> shippingRates = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
					By.xpath("//div[@id='order-shipping-method-choose']//li[contains(@class,'admin__field-option')]")));

			shippingRates.get(random.nextInt(shippingRates.size())).click();
		}

		try {
			Thread.sleep(500);
		} catch (Exception e) {
			e.printStackTrace();
		}

		scrollToElement(sendConfirmationButton);

		try {
			Thread.sleep(300);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Uncheck send confirmation email check box");
		sendConfirmationButton.click();
		logger.info("Adding random order comments");
		order_comments.sendKeys(fakeData().lorem().paragraph(2));
		logger.info("clicking on submittButton");
		submittButton.click();
		waitUntillElementVisible(sucessMessage);
		logger.info("Waiting for success message");
		logger.info(sucessMessage.getText().strip());
	}
}
