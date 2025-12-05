package Org.SeleniumJava.Magento2;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import Org.SeleniumJava.baseClass;

public class generalMagento2 extends baseClass {

	String url = "http://php72.webgility.com/magento230_test/admin/";
	String username = "aditya";
	String password = "Magneto@123";

	@Test
	public void login_magento2() {
		String menu = "sales";
		String sub_menuItem = "orders";
		driver.get(url);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(45));
		WebElement loginField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
		loginField.sendKeys(username);
		driver.findElement(By.id("login")).sendKeys(password);
		driver.findElement(By.cssSelector(".action-login")).click();
		List<WebElement> nav_items = wait.until(ExpectedConditions
				.visibilityOfAllElementsLocatedBy(By.cssSelector(".admin__menu ul li[aria-haspopup=\"true\"]")));
		for (WebElement element : nav_items) {
			System.out.println(element.getText());
			if (element.getText().strip().equalsIgnoreCase(menu)) {
				element.click();
				break;
			}
		}
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//div[@aria-labelledby='menu-magento-" + menu + "-" + menu + "']")));
		List<WebElement> sub_menuItems = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//div[@aria-labelledby='menu-magento-" + menu + "-" + menu + "'] //ul //li //a //span")));
		for (WebElement element : sub_menuItems) {
			if (element.getText().equalsIgnoreCase(sub_menuItem)) {
				element.click();
				break;
			}
		}

		WebElement create_orderButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("add")));
		create_orderButton.click();
		List<String> list_of_customers = Arrays.asList("michael.brown@example.com", "emily.davis@example.com",
				"robert.wilson@example.com", "sarah.johnson@example.com");
		Random random = new Random();
		String selected_customer = list_of_customers.get(random.nextInt(list_of_customers.size()));
		WebElement emailField = wait
				.until(ExpectedConditions.elementToBeClickable(By.id("sales_order_create_customer_grid_filter_email")));

		emailField.clear(); // Optional: ensures no leftover text
		emailField.sendKeys(selected_customer);

		// Use Actions to send ENTER directly to the same element
		new Actions(driver).sendKeys(emailField, Keys.ENTER).perform();

		WebElement loading_spinner = driver.findElement(By.xpath("//div[@class='loading-mask'] //div"));
		wait.until(ExpectedConditions.invisibilityOf(loading_spinner));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//td[@class=' col-name  ']")));
		driver.findElement(By.xpath("//td[@class=' col-name  ']")).click();
		wait.until(ExpectedConditions.invisibilityOf(loading_spinner));
		WebElement store_location = wait.until(ExpectedConditions.elementToBeClickable(By.id("store_1")));
		store_location.click();
		wait.until(ExpectedConditions.invisibilityOf(loading_spinner));
		try {
			Thread.sleep(500);
		} catch (Exception e) {
			e.printStackTrace();
		}
		WebElement add_productButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("add_products")));
		add_productButton.click();
		List<WebElement> list_sku = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//td[@class=' col-sku                                        ']")));
		List<WebElement> quantity_box = driver
				.findElements(By.xpath("//td[@class=' col-qty                                        ']"));
		int randomNum = random.nextInt(list_sku.size()) + 1; // +1 because XPath starts from 1

		if (list_sku.size() == quantity_box.size() && !list_sku.isEmpty()) {
			System.out.println(randomNum + " First");

			// Click the SKU cell
			list_sku.get(randomNum - 1).click();

			try {
				Thread.sleep(300);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			System.out.println(randomNum + " Second");

			// Target the input inside the qty cell of that row
			WebElement qtyInput = driver
					.findElement(By.xpath("(//table[@id='sales_order_create_search_grid_table']//tbody//tr)["
							+ randomNum + "]//td[contains(@class,'col-qty')]//input"));

			qtyInput.clear();
			qtyInput.sendKeys(String.valueOf(random.nextInt(2, 6)));

			WebElement addSelectedProduct = wait.until(ExpectedConditions
					.visibilityOfElementLocated((By.xpath("//button[@onclick='order.productGridAddSelected()']"))));

			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
					addSelectedProduct);
			addSelectedProduct.click();

			WebElement cashOnDelivery = wait.until(ExpectedConditions.visibilityOfElementLocated(By
					.xpath("//div[@id='order-billing_method_form'] //dl //dt //input[@id='p_method_cashondelivery']")));
			assert cashOnDelivery.isDisplayed();
			jsExecutor.executeScript("arguments[0].scrollIntoView", cashOnDelivery);
			cashOnDelivery.click();
			wait.until(ExpectedConditions.invisibilityOf(loading_spinner));

			if (!driver.findElement(By.linkText("Get shipping methods and rates")).isDisplayed()
					&& driver.findElement(By.xpath("//div[@id='shipping-method-overlay'] //span")).isDisplayed()) {
				System.out.println("Shipping Method not displayed");
				System.out
						.println(driver.findElement(By.xpath("//div[@id='shipping-method-overlay'] //span")).getText());
			} else {
				driver.findElement(By.linkText("Get shipping methods and rates")).click();
//				wait.until(ExpectedConditions
//						.invisibilityOfElementLocated(By.cssSelector("div[class='popup popup-loading']")));
				WebElement shippingContainer = wait
						.until(ExpectedConditions.visibilityOfElementLocated(By.id("order-shipping-method-choose")));

				List<WebElement> shippingRates = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By
						.xpath("//div[@id='order-shipping-method-choose']//li[contains(@class,'admin__field-option')]")));

				shippingRates.get(random.nextInt(shippingRates.size())).click();

			}
			;

			try {
				Thread.sleep(300);
			} catch (Exception e) {
				e.printStackTrace();
			}
			WebElement sendConfirmation = driver.findElement(
					By.xpath("//div[@class='admin__field admin__field-option field-email-order-confirmation']"));

			// Scroll into view (corrected)
			jsExecutor.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
					sendConfirmation);
			try {
				Thread.sleep(500);
			} catch (Exception e) {
				e.printStackTrace();
			}
			sendConfirmation.click();
			driver.findElement(By.xpath("//div[@class='admin__field admin__field-option field-append-comments']"))
					.click();
			WebElement orderComment = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[@class='admin__field-control'] //textarea[@id='order-comment']")));

			Faker fake = new Faker();
			orderComment.sendKeys(fake.lorem().paragraph(2));
			driver.findElement(By.xpath("(//button //span[text()='Submit Order'])[2]")).click();

		}

	}

	@Test
	public void addRandomProducts() {
		
		
		
		String menu = "catalog";
		String sub_menuItem = "products";
		driver.get(url);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(45));
		WebElement loginField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
		loginField.sendKeys(username);
		driver.findElement(By.id("login")).sendKeys(password);
		driver.findElement(By.cssSelector(".action-login")).click();
		for(int i=0; i<4; i++) {
		List<WebElement> nav_items = wait.until(ExpectedConditions
				.visibilityOfAllElementsLocatedBy(By.cssSelector(".admin__menu ul li[aria-haspopup=\"true\"]")));
		for (WebElement element : nav_items) {
			System.out.println(element.getText());
			if (element.getText().strip().equalsIgnoreCase(menu)) {
				element.click();
				break;
			}
		}
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//div[@aria-labelledby='menu-magento-" + menu + "-" + menu + "']")));
		List<WebElement> sub_menuItems = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//div[@aria-labelledby='menu-magento-" + menu + "-" + menu + "'] //ul //li //a //span")));
		for (WebElement element : sub_menuItems) {
			if (element.getText().equalsIgnoreCase(sub_menuItem)) {
				element.click();
				break;
			}
		}
		try {
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			WebDriverWait shortWait=new WebDriverWait(driver, Duration.ofSeconds(5));
		    WebElement popupClose = shortWait.until(
		        ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='modal-title'] //following-sibling::button"))
		    );
		    popupClose.click();
		    System.out.println("Popup appeared and was closed.");
		} catch (Exception e) {
		    System.out.println("Popup did not appear, continuing execution.");
		}
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//tbody //tr[@class='data-row']")));
		WebElement addProductsButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.id("add_new_product-button")));
		addProductsButton.click();
		WebElement advance_pricingLink = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Advanced Pricing')]")));
		driver.findElement(By.xpath("//div[@class='admin__field _required' and .//span[text()='Product Name']]//input"))
				.sendKeys(inventoryItem.inventoryItemMagento2().get("name"));
		try {
			Thread.sleep(500);
		} catch (Exception e) {
			e.printStackTrace();
		}
		WebElement SKUTitle = driver.findElement(By.xpath("//span[text()='SKU']"));
		driver.findElement(RelativeLocator.with(By.xpath("//input[@class='admin__control-text']")).near(SKUTitle))
				.clear();
		driver.findElement(RelativeLocator.with(By.xpath("//input[@class='admin__control-text']")).near(SKUTitle))
				.sendKeys(inventoryItem.inventoryItemMagento2().get("sku"));
		WebElement priceTitle = driver.findElement(By.xpath("//span[text()='Price']"));
		driver.findElement(
				RelativeLocator.with(By.xpath("//input[@class='admin__control-text']")).toRightOf(priceTitle))
				.sendKeys(inventoryItem.inventoryItemMagento2().get("price"));

		WebElement weightTitile = driver.findElement(By.xpath("//span[text()='Weight']"));
		driver.findElement(RelativeLocator.with(By.xpath("//input[@class='admin__control-text']")).near(weightTitile))
				.sendKeys(inventoryItem.inventoryItemMagento2().get("weight"));
//		WebElement productVisiblity=driver.findElement(By.xpath("//select[@name='product[visibility]']"));
//		org.openqa.selenium.support.ui.Select sc=new org.openqa.selenium.support.ui.Select(productVisiblity);
		Random random = new Random();
//		sc.selectByIndex(random.nextInt(0,5));
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		WebElement categoriesField = driver
				.findElement(By.xpath("(//div[@class='action-select admin__action-multiselect'])[2]"));
		jsExecutor.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				categoriesField);
		try {
			Thread.sleep(300);
		} catch (Exception e) {
			e.printStackTrace();
		}
		categoriesField.click();
		List<WebElement> categories = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(
				"//div[@class='action-menu _active']  //ul //li //div  //label[@class='admin__action-multiselect-label']")));
		categories.get(random.nextInt(categories.size())).click();
		try {
			Thread.sleep(300);
		} catch (Exception e) {
			e.printStackTrace();
		}
		categoriesField.click();
		WebElement assignSourcesButton = driver.findElement(By.xpath("//span[text()='Assign Sources']"));
		jsExecutor.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				assignSourcesButton);
		assignSourcesButton.click();
		try{
			Thread.sleep(1000);
		} catch(Exception e) {
			e.printStackTrace();
		}
		WebElement defaultSource = wait.until(ExpectedConditions.elementToBeClickable(By.id("idscheckdefault")));
		defaultSource.click();
		try {
			Thread.sleep(300);
		} catch (Exception e) {
			e.printStackTrace();
		}
		driver.findElement(By.xpath("(//button[@class='action-primary'] //span[text()='Done'])[5]")).click();
		WebElement quantityField = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//input[@name='sources[assigned_sources][0][quantity]']")));
		quantityField.clear();
		quantityField.sendKeys(inventoryItem.inventoryItemMagento2().get("quantity"));
//		WebElement descriptionField = wait.until(
//				ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='fieldset-wrapper-title'])[2]")));
//		jsExecutor.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
//				descriptionField);
//		descriptionField.click();
//		wait.until(ExpectedConditions.elementToBeSelected(By.xpath("//span[text()='Show / Hide Editor']")));
//		WebElement iframElement = driver.findElement(By.xpath("//iframe[@id='product_form_description_ifr']"));
//		driver.switchTo().frame(iframElement);
//		WebElement descriptionFieldBox = driver.findElement(By.xpath("//body[@data-id='product_form_description']"));
//		descriptionFieldBox.click();
//		descriptionFieldBox.sendKeys("Hello World!");
		WebElement saveButton=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[title='Save']:first-child")));
		saveButton.click();
		}
	}

}
