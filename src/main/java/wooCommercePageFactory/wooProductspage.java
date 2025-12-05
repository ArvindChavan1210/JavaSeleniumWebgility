package wooCommercePageFactory;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.github.javafaker.Faker;

import Org.SeleniumJava.abstractClass;
import meWebgPageFactory.loginPage;

public class wooProductspage extends abstractClass {

	WebDriver driver;
	private static final Logger logger = LoggerFactory.getLogger(loginPage.class);

	public wooProductspage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Add New")
	WebElement addnewButton;
	@FindBy(id = "publish")
	WebElement publishButton;
	@FindBy(xpath = "//div[@id='titlewrap'] //input")
	WebElement productTitle;
	@FindBy(xpath = "//button[@id='content-html']")
	WebElement longProductDescriptionText;
	@FindBy(css = "#content")
	WebElement productLongDescriptionField;
	@FindBy(xpath = "//div[@id='taxonomy-product_cat']//li//a[text()='Most Used']")
	WebElement mostusedProductCategories;
	@FindBy(xpath = "//div[@id='product_cat-pop']//ul//li//label")
	List<WebElement> productCategories_options;
	@FindBy(id = "_regular_price")
	WebElement productPriceField;
	@FindBy(linkText = "Inventory")
	WebElement inventory_tab;
	@FindBy(id = "_sku")
	WebElement skuField;
	@FindBy(id = "_manage_stock")
	WebElement manageStockCheckBox;
	@FindBy(id = "_stock")
	WebElement stock_field;
	@FindBy(linkText = "Shipping")
	WebElement shippingButton;
	@FindBy(id = "_weight")
	WebElement product_weightField;
	@FindBy(id="excerpt-html")
	WebElement productshortDescription_textButton;
	@FindBy(xpath="//div[@id='wp-excerpt-editor-tools'] //following-sibling::div[@id='wp-excerpt-editor-container'] //textarea")
	WebElement shortdescription;
	@FindBy(linkText = "View Product")
	WebElement viewProductButton;
	
	
	
	public void addRandomProduct() {
		logger.info("|| Adding random product to WooCommerce ||");
		logger.info("Waiting for Add products button");
		try {
			Thread.sleep(500);
		} catch (Exception e) {
			e.printStackTrace();
		}
		waitUntillElementClickable(addnewButton);
		assert addnewButton.isEnabled();
		logger.info("Add new button is clickable hence clicking");
		addnewButton.click();
		logger.info("Add new button clicked, waiting for publish button locator");
		waitUntillElementClickable(publishButton);
		assert publishButton.isEnabled();
		logger.info("Add product page is loaded and publish button is clickable.\n\tGetting product name...");
		String productName = random_product().get("productName");
		assert productTitle.isDisplayed();
		logger.info("Entering product name");
		productTitle.sendKeys(productName);
		logger.info("Product name entered, clicking on long product description text button");
		waitUntillElementClickable(longProductDescriptionText);
		assert longProductDescriptionText.isEnabled();
		longProductDescriptionText.click();
		logger.info("long product description text button clicked, entering long product description");
		productLongDescriptionField.sendKeys(random_product().get("longDescription"));
		logger.info("Long product description entered now clicking on most used categories button");
		try {
			Thread.sleep(300);
		} catch (Exception e) {
			e.printStackTrace();
		}
		JavascriptExecutor jsexecutor = (JavascriptExecutor) driver;
		jsexecutor.executeScript("window.scrollBy(0,750)");
		logger.info("clicking on most used product categories");
		waitUntillElementClickable(mostusedProductCategories);
		assert mostusedProductCategories.isEnabled();
		mostusedProductCategories.click();
		logger.info("most used product categories list is displayed, slecting random option from the list");
		Random random = new Random();
		String productPrice = String.valueOf(random.nextInt(50, 199));
		String quantity = String.valueOf(random.nextInt(100, 999));
		productCategories_options.get(random.nextInt(productCategories_options.size())).click();
		logger.info("Random category option from the list is selected, now entering random product price");
		productPriceField.clear();
		productPriceField.sendKeys(productPrice);
		logger.info("Entered random product price, clicking on inventory field");
		assert inventory_tab.isEnabled();
		inventory_tab.click();
		logger.info("Waiting for SKU Field to enter sku value");
		waitUntillElementVisible(skuField);
		assert skuField.isDisplayed();
		skuField.sendKeys(random_product().get("sku"));
		logger.info("SKU Value entered, now clicking on manage stock check box");
		manageStockCheckBox.click();
		logger.info("Manage Stock Button is clicked, now entering the quantity");
		stock_field.clear();
		stock_field.sendKeys(quantity);
		logger.info("Enterned quantity, clicking on shipping field to enter weight of the product");
		shippingButton.click();
		logger.info("Shipping button clicked waiting for visibility of weight field");
		waitUntillElementVisible(product_weightField);
		assert product_weightField.isDisplayed();
		double weight = random.nextDouble(2.50, 5.50);
		String formattedWeight = String.format("%.2f", weight);
		logger.info("Weight field is displayed, entering random weight");
		product_weightField.sendKeys(formattedWeight);
		logger.info("Random weight entered, clicking on product short description text button");
		try {
			Thread.sleep(500);
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
		}
		
		jsexecutor.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", productshortDescription_textButton);
		productshortDescription_textButton.click();
		logger.info("Product short descriptiont ext button clicked,entering product short description");
		shortdescription.sendKeys(random_product().get("shortDescription"));
		try {
			Thread.sleep(200);
		}catch(Exception e) {
			logger.error(e.getMessage(),e);
		}
		logger.info("Product short description entered, clicking on publish button");
		jsexecutor.executeScript("window.scrollBy(0,-600)");
		waitUntillElementClickable(publishButton);
		publishButton.click();
		logger.info("Publish button clicked waiting for view product button clickable");
		waitUntillElementClickable(viewProductButton);

	}

	public static HashMap<String, String> random_product() {
		Random random = new Random();

		List<String> vendors = Arrays.asList("Grainger", "MSC Industrial Supply", "Fastenal", "Motion Industries",
				"Applied Industrial Technologies", "Rexel", "Ferguson", "HD Supply", "Parker Hannifin", "Eaton", "SKF",
				"Timken", "Emerson Electric", "Bosch Rexroth", "W.W. Grainger");

		List<String> products = Arrays.asList("Ball Bearing", "Roller Chain", "Gearbox", "Hydraulic Pump",
				"Pneumatic Cylinder", "Linear Actuator", "Timing Belt", "Sprocket", "V-Belt", "Coupling",
				"Universal Joint", "Worm Gear", "Thrust Washer", "Retaining Ring", "Oil Seal", "Grease Fitting",
				"Shaft Collar", "Flexible Hose", "Pipe Fitting", "Compression Spring", "Tension Spring", "Disc Brake",
				"Caliper", "Hydraulic Hose", "Solenoid Valve", "Check Valve", "Gate Valve", "Needle Valve",
				"Ball Valve", "Pressure Gauge", "Thermocouple", "Heat Exchanger", "Radiator", "Fan Blade", "Pulley",
				"Drive Shaft", "Clutch Plate", "Flywheel", "Brake Pad", "Roller Bearing", "Needle Bearing", "Shaft",
				"O-Ring", "Gasket", "Manifold", "Expansion Joint", "Threaded Rod", "Anchor Bolt", "Hex Nut",
				"Lock Washer", "Machine Screw");

		String product_name = vendors.get(random.nextInt(vendors.size())) + " "
				+ products.get(random.nextInt(products.size())) +"_" +String.valueOf(random.nextInt(100, 999));

		String vendorPart = vendors.get(random.nextInt(vendors.size()));
		vendorPart = vendorPart.length() >= 3 ? vendorPart.substring(0, 3) : vendorPart;

		String productPart = products.get(random.nextInt(products.size()));
		productPart = productPart.length() >= 3 ? productPart.substring(0, 3) : productPart;

		String SKU = vendorPart + "_" + productPart +"_" +String.valueOf(random.nextInt(100, 999));

		Faker fake = new Faker();
//		System.out.println(fake.lorem().sentence());
		HashMap<String, String> productInfo = new HashMap<String, String>();
		productInfo.put("productName", product_name);
		productInfo.put("sku", SKU);

		productInfo.put("longDescription", fake.lorem().paragraph(2));
		productInfo.put("shortDescription", fake.lorem().sentence());

		return productInfo;

	}

}
