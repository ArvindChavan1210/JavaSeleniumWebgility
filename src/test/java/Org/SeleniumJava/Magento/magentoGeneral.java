package Org.SeleniumJava.Magento;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import Org.SeleniumJava.baseClass;

public class magentoGeneral extends baseClass {

	String url = "https://magentostore.webgility.com/magento1923/index.php/admin/index/index/key/1074b92d0157bd605f6c37fefc74a183/";
	String username = "mgadmin";
	String password = "Mgusr@wg1923";

	@Test
	public void loginMagento() {

		driver.get(url);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement userNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
		userNameField.sendKeys(username);
		driver.findElement(By.id("login")).sendKeys(password);
		driver.findElement(By.xpath("//div[@class='form-buttons']//input[@type='submit']")).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("header")));

		try {
			if (driver.findElement(By.id("message-popup-window")).isDisplayed()) {
				driver.findElement(By.xpath("//div[@class='message-popup-head']//span")).click();
			}
		} catch (NoSuchElementException ignored) {
		}

		List<WebElement> navItems = wait
				.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='nav-bar']//li")));

		for (WebElement element : navItems) {
			if (element.getText().equalsIgnoreCase("Sales")) {
				Actions act = new Actions(driver);
				act.moveToElement(element).perform();

				try {
					Thread.sleep(300);
				} catch (Exception e) {
					e.printStackTrace();
				}

				List<WebElement> subItems = driver.findElements(By.xpath("//li[@class='  level1']//span"));
				for (WebElement element1 : subItems) {
					if (element1.getText().equalsIgnoreCase("Orders")) {
						element1.click();
						break;
					}
				}
				break;
			}
		}

		WebElement createOrderButton = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("(//button//span[text()='Create New Order'])[1]")));
		createOrderButton.click();

		try {
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		List<String> customerNames=Arrays.asList("Jennifer Jone","Ara Spencer","Abbey Armstrong","George Bopp","Adell Osinski");

//		List<WebElement> customersList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
//				By.xpath("//*[@id=\"sales_order_create_customer_grid_table\"]/tbody/tr /td[2]")));

		Random random = new Random();
		WebElement customerNamesField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sales_order_create_customer_grid_filter_name")));
		Actions act=new Actions(driver);
		customerNamesField.sendKeys(customerNames.get(random.nextInt(customerNames.size())));
		try {
			Thread.sleep(200);
		}catch(Exception e) {
			e.printStackTrace();
		}
		act.sendKeys(Keys.ENTER).build().perform();
		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.cssSelector("div[id='loading-mask'] #loading_mask_loader")));
		WebElement customer=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='sales_order_create_customer_grid'] //div[@class='grid'] //tbody")));
		System.out.println(customer.getText().trim());
		customer.click();
//		customersList.get(random.nextInt(customersList.size())).click();
		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.cssSelector("div[id='loading-mask'] #loading_mask_loader")));
		WebElement addProductButton = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[@class='scalable add'] //span[contains(text(),'Add Products')]")));
		addProductButton.click();
		int j = 0;
		List<WebElement> tableHeading = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//table[@id='sales_order_create_search_grid_table'] //tr[@class='headings'] //th")));
		for (WebElement heading : tableHeading) {
			j++;
			if (heading.getText().equalsIgnoreCase("Product Name")) {
				break;
			}

		}
		List<WebElement> checkBoxes = driver.findElements(By.xpath("//td[@class='a-center ']"));
		int selectItem = 1 + random.nextInt(checkBoxes.size() - 1);
		int fillBox = selectItem + 1;
		checkBoxes.get(selectItem).click();
		WebElement quantityReq = driver
				.findElement(By.xpath("(//td[@class='a-center last'] //input) [" + fillBox + "]"));
		quantityReq.clear();
		quantityReq.sendKeys(String.valueOf(random.nextInt(2, 5)));
		WebElement addSelectedProductButton = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//button[@onclick='order.productGridAddSelected()']")));
		addSelectedProductButton.click();
		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.cssSelector("div[id='loading-mask'] #loading_mask_loader")));
		
		try {
			Thread.sleep(500);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		List<WebElement> paymentMethods = driver.findElements(By.xpath("//dl[@class='payment-methods']//dt//label"));
		List<WebElement> validMethods = new ArrayList<>();
		for (WebElement method : paymentMethods) {
		    String text = method.getText().trim();
		    if (!text.contains("Credit Card") && !text.contains("Purchase Order")) {
		        validMethods.add(method);
		    }
		}


		WebElement randomMethod = validMethods.get(random.nextInt(validMethods.size()));
		randomMethod.click();
		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.cssSelector("div[id='loading-mask'] #loading_mask_loader")));
		driver.findElement(By.cssSelector("#order-shipping-method-summary a")).click();
		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.cssSelector("div[id='loading-mask'] #loading_mask_loader")));
		WebElement freeShipping = wait
				.until(ExpectedConditions.elementToBeClickable(By.id("s_method_freeshipping_freeshipping")));
		WebElement flatRate = driver.findElement(By.id("s_method_flatrate_flatrate"));
		List<WebElement> shippingMethods = Arrays.asList(freeShipping, flatRate);
		shippingMethods.get(random.nextInt(shippingMethods.size())).click();
		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.cssSelector("div[id='loading-mask'] #loading_mask_loader")));
		Faker fake = new Faker();
		String message = fake.shakespeare().hamletQuote();
		driver.findElement(By.xpath("(//textarea[contains(@id, 'giftmessage_') and contains(@id, '_message')])[2]"))
				.sendKeys(message);
	
		WebElement adressTelephone = driver.findElement(By.id("order-billing_address_telephone"));
		if (adressTelephone.getDomAttribute("value").trim().isEmpty()) {
		    adressTelephone.sendKeys("+1" + fake.phoneNumber().cellPhone());
		}
		try {
			Thread.sleep(500);
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("Clicking of send email confirmation checkbox");
		WebElement sendConfirmation = wait.until(ExpectedConditions.elementToBeClickable(By.id("send_confirmation")));
		assert sendConfirmation.isSelected();
		sendConfirmation.click();
		WebElement submitButton = driver.findElement(By.xpath("//button[@id='submit_order_top_button']"));
		JavascriptExecutor jsex=(JavascriptExecutor) driver;
		 jsex.executeScript("arguments[0].click();", submitButton);
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[@class='success-msg']")));
	}

}
