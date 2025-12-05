package Org.SeleniumJava.wooCommerce;

import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import Org.SeleniumJava.baseClass;

public class general extends baseClass {

	String url = "https://admin:Adm!n@woo551@php74.webgility.com/woocommerce551/wp-login.php";
	String username = "admin";
	String password = "Adm!n@woo551";

	@Test
	public void login() {
		try {

			Thread.sleep(1500);
			driver.get(url);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement user_name = wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("user_login"))));
			user_name.sendKeys(username);
			driver.findElement(By.id("user_pass")).sendKeys(password);
			driver.findElement(By.id("wp-submit")).click();
			WebElement dashboardPageLocator = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("adminmenuwrap")));
			if (!dashboardPageLocator.isDisplayed()) {
				WebElement admin_email_skip = wait
						.until(ExpectedConditions.visibilityOf(driver.findElement(By.linkText("Remind me later"))));
				admin_email_skip.click();
			}

			for (int i = 0; i < 5; i++) {

				// open base domain first

				List<WebElement> navigationPanelItems = wait.until(ExpectedConditions
						.visibilityOfAllElements(driver.findElements(By.xpath("//div[@class='wp-menu-name']"))));
				for (WebElement element : navigationPanelItems) {
					System.out.println(element.getText().strip());
					if (element.getText().equalsIgnoreCase("WooCommerce")) {
						element.click();
						break;
					}
				}

				WebElement orders = wait
						.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Orders ']")));
				orders.click();

				WebElement addOrder = wait
						.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Add order")));
				addOrder.click();

				WebElement createButton = wait
						.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Create']")));

				WebElement customerDropDown = wait
						.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Guest']")));
				customerDropDown.click();

				WebElement customerNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//span[@class='select2-search select2-search--dropdown'] //input")));
				customerNameField.sendKeys("a");

				Thread.sleep(2000);

				List<WebElement> customerNames = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath(
						("//span[@class='select2-results'] //ul[contains(@class,'select2-results__options')]/li")), 0));

				Random random = new Random();
				customerNames.get(random.nextInt(customerNames.size())).click();

				driver.findElement(By.xpath("//p[@class='add-items'] //button[text()='Add item(s)']")).click();
				List<WebElement> addProductButtonOptions = wait
						.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(
								"//div[@class='wc-order-data-row wc-order-add-item wc-order-data-row-toggle'] //button")));
				for (WebElement element : addProductButtonOptions) {
					if (element.getText().strip().contentEquals("Add product(s)")) {
						element.click();
						break;
					}
				}

				WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(
						By.xpath("//div[@class='wc-backbone-modal-content'] //button[@id='btn-ok']")));
				driver.findElement(By.xpath("//div[@class='wc-backbone-modal-content'] //span[@class='selection']"))
						.click();
				driver.findElement(By.xpath("//span[@class='select2-search select2-search--dropdown'] //input"))
						.sendKeys("tes");
				Thread.sleep(2000);
				List<WebElement> productList = wait.until(ExpectedConditions
						.visibilityOfAllElementsLocatedBy(By.xpath("//span[@class='select2-results'] //ul //li")));
				productList.get(random.nextInt(productList.size())).click();
				WebElement productQty = driver.findElement(By.xpath("//input[@name='item_qty']"));
				productQty.sendKeys(String.valueOf(random.nextInt(3, 5)));
				addButton.click();
				System.out.println("Waiting for Table to visible");
				wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//table[@class='woocommerce_order_items']")));
				System.out.println("Table to visible, clicking on create");
				JavascriptExecutor executor = (JavascriptExecutor) driver;
				executor.executeScript("scrollBy(0,-1500)");
				createButton.click();
				Thread.sleep(500);

			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	@Test
	public void createProduct() {
		try {

			Thread.sleep(1500);
			driver.get(url);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement user_name = wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("user_login"))));
			user_name.sendKeys(username);
			driver.findElement(By.id("user_pass")).sendKeys(password);
			driver.findElement(By.id("wp-submit")).click();
			WebElement dashboardPageLocator = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("adminmenuwrap")));
			if (!dashboardPageLocator.isDisplayed()) {
				WebElement admin_email_skip = wait
						.until(ExpectedConditions.visibilityOf(driver.findElement(By.linkText("Remind me later"))));
				admin_email_skip.click();
			}

			List<WebElement> navigationPanelItems = wait.until(ExpectedConditions
					.visibilityOfAllElements(driver.findElements(By.xpath("//div[@class='wp-menu-name']"))));
			for (WebElement element : navigationPanelItems) {
				System.out.println(element.getText().strip());
				if (element.getText().equalsIgnoreCase("Products")) {
					element.click();
					break;
				}
			}
			
			for (int i = 0; i < 2; i++) {
				WebElement addProductButton = wait
						.until(ExpectedConditions.elementToBeClickable(By.linkText("Add New")));
				addProductButton.click();
				WebElement publishButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("publish")));
				String productName = random_product().get("productName");
				driver.findElement(By.xpath("//div[@id='titlewrap'] //input")).sendKeys(productName);
				driver.findElement(By.xpath("//button[@id='content-html']")).click();
				driver.findElement(By.cssSelector("#content")).sendKeys(random_product().get("longDescription"));
				Thread.sleep(300);
				JavascriptExecutor jsexecutor = (JavascriptExecutor) driver;
				jsexecutor.executeScript("window.scrollBy(0,750)");
				WebElement product_Cat = driver
						.findElement(By.xpath("//div[@id='taxonomy-product_cat']//li//a[text()='Most Used']"));

				product_Cat.click();
				Thread.sleep(500);
				List<WebElement> categories_options = driver
						.findElements(By.xpath("//div[@id='product_cat-pop']//ul//li//label"));
				Random random = new Random();
				String productPrice = String.valueOf(random.nextInt(50, 199));
				String quantity = String.valueOf(random.nextInt(100, 999));
				categories_options.get(random.nextInt(categories_options.size())).click();
				driver.findElement(By.id("_regular_price")).sendKeys(productPrice);
				WebElement inventory_tab = wait
						.until(ExpectedConditions.elementToBeClickable(By.linkText("Inventory")));
				inventory_tab.click();
				WebElement sku_field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("_sku")));
				sku_field.sendKeys(random_product().get("sku"));
				driver.findElement(By.id("_manage_stock")).click();
				WebElement stock_field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("_stock")));
				stock_field.clear();
				stock_field.sendKeys(quantity);
				driver.findElement(By.linkText("Shipping")).click();
				WebElement product_weight = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("_weight")));
				double weight = random.nextDouble(2.50, 5.50);
				String formattedWeight = String.format("%.2f", weight);
				product_weight.sendKeys(formattedWeight);
				Thread.sleep(500);
				jsexecutor.executeScript("window.scrollBy(0,750)");
//				driver.findElement(By.xpath("//button[@id='content-html']")).click();
				WebElement short_description = wait
						.until(ExpectedConditions.visibilityOfElementLocated(By.id("content")));
				short_description.sendKeys(random_product().get("shortDescription"));
				Thread.sleep(200);
				publishButton.click();
				wait.until(ExpectedConditions.elementToBeClickable(By.linkText("View Product")));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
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
				+ products.get(random.nextInt(products.size()));

		String vendorPart = vendors.get(random.nextInt(vendors.size()));
		vendorPart = vendorPart.length() >= 3 ? vendorPart.substring(0, 3) : vendorPart;

		String productPart = products.get(random.nextInt(products.size()));
		productPart = productPart.length() >= 3 ? productPart.substring(0, 3) : productPart;

		String SKU = vendorPart + "_" + productPart;

		Faker fake = new Faker();
		System.out.println(fake.lorem().sentence());
		HashMap<String, String> productInfo = new HashMap<String, String>();
		productInfo.put("productName", product_name);
		productInfo.put("sku", SKU);

		productInfo.put("longDescription", fake.lorem().paragraph(2));
		productInfo.put("shortDescription", fake.lorem().sentence());

		return productInfo;

	}

	public static void main(String[] args) {
		random_product();
	}

}
