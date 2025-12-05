package Org.SeleniumJava.ShopifyMewebg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class newUnpaidOrders {

	static WebDriver driver;

	public newUnpaidOrders() {
		// Correct driver setup for Firefox
		WebDriverManager.firefoxdriver().setup();

		// Configure options
		FirefoxOptions options = new FirefoxOptions();
		options.addArguments("--disable-popup-blocking");
		options.addArguments("--start-maximized");

		newUnpaidOrders.driver = new FirefoxDriver(options);
	}

	public static void createOrders() {
		try {
			// Set up driver and wait
			new newUnpaidOrders(); // This sets up driver with FirefoxOptions
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			driver.manage().window().maximize(); // Optional with start-maximized

			// Navigate to login page
			driver.get(
					"https://accounts.shopify.com/lookup?rid=96da0d42-6902-4e06-8a41-b693f8714862&verify=1745400710-ANR83rYnTSNU4aqyQ9ThCORP4gEYvGIMN9PT1FBvMes%3D");

			driver.findElement(By.id("account_email")).sendKeys("shivpalr+1@webgility.com");

			WebElement continueButton = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
			continueButton.click();

			// Wait for password field to appear and enter password
			WebElement passwordField = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("account_password")));
			passwordField.sendKeys("Wglmewebg#3");
			Thread.sleep(2000);

			assert driver.findElement(By.xpath("//button[@type='submit']")).isEnabled();
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			WebElement homeButton = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='ui-navbar__logo']")));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", homeButton);
			homeButton.click();
			WebElement accountPick = wait.until(ExpectedConditions.visibilityOf(driver.findElement(
					By.xpath("//div[@class='account-picker__item-content choose-account-card__content']"))));
			accountPick.click();

			Thread.sleep(5500);
			for (int i=0; i<2; i++) {
				
				System.out.println("Order Created :"+i);
				
			WebElement Orders = wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector(
					"li.Polaris-Navigation__ListItem:nth-child(2) > div:nth-child(1) > div:nth-child(1) > a"))));
			Orders.click();
			Thread.sleep(4500);

			WebElement createOrderButton = driver.findElement(By.xpath("//span[text()='Create order']"));
			createOrderButton.click();
			Thread.sleep(4500);

			driver.findElement(By.cssSelector(
					"html.p-theme-light body div#app div._OuterContainer_nsui9_19 div#AppFrame._AppFrame_4mtrp_28 div div.Polaris-Frame.Polaris-Frame--notFullScreen.Polaris-Frame--hasNav.Polaris-Frame--hasTopBar div#AppFrameBevel.Polaris-Frame__DarkOverlay main#AppFrameMain.Polaris-Frame__Main.Polaris-Frame__NoScrollbarGutterLine div#AppFrameScrollable.Polaris-Frame__Scrollable.Polaris-Scrollable.Polaris-Scrollable--vertical.Polaris-Scrollable--scrollbarWidthThin._ChildContainer_r6730_7 div.Polaris-Frame__Content div.Polaris-Frame__ScrollbarSafeArea div.Polaris-Page div div._DraftOrderLayout_13ccx_21 div.Polaris-Layout div.Polaris-Layout__Section div.Polaris-LegacyCard div.Polaris-LegacyCard__Section.Polaris-LegacyCard__Section--hideOnPrint.Polaris-LegacyCard__LastSectionPadding div.Polaris-BlockStack div.Polaris-InlineStack div.Polaris-Box div.Polaris-Labelled--hidden div.Polaris-Connected div.Polaris-Connected__Item div button.Polaris-Button.Polaris-Button--pressable.Polaris-Button--variantSecondary.Polaris-Button--sizeLarge.Polaris-Button--textAlignCenter"))
					.click();
			wait.until(ExpectedConditions.visibilityOf(driver.findElement(
					By.xpath("//div[@class='Polaris-Modal-Dialog__Modal Polaris-Modal-Dialog--sizeFullScreen']"))));
			driver.findElement(By.xpath(
					"/html/body/div[1]/div[2]/div[24]/div[1]/div/div/div/div[1]/div[2]/div/div/div[2]/div/div/ul/li[1]/div/div"))
					.click();

			assert driver.findElement(By.cssSelector(
					"html.p-theme-light body div#app div#PolarisPortalsContainer div.p-theme-light.Polaris-ThemeProvider--themeContainer div div.Polaris-Modal-Dialog__Container div div.Polaris-Modal-Dialog div.Polaris-Modal-Dialog__Modal.Polaris-Modal-Dialog--sizeFullScreen div.Polaris-Modal-Footer div.Polaris-InlineStack div.Polaris-Box div.Polaris-InlineStack div.Polaris-InlineStack div div.Polaris-InlineStack button.Polaris-Button.Polaris-Button--pressable.Polaris-Button--variantPrimary.Polaris-Button--sizeMedium.Polaris-Button--textAlignCenter"))
					.isEnabled();
			driver.findElement(By.cssSelector(
					"html.p-theme-light body div#app div#PolarisPortalsContainer div.p-theme-light.Polaris-ThemeProvider--themeContainer div div.Polaris-Modal-Dialog__Container div div.Polaris-Modal-Dialog div.Polaris-Modal-Dialog__Modal.Polaris-Modal-Dialog--sizeFullScreen div.Polaris-Modal-Footer div.Polaris-InlineStack div.Polaris-Box div.Polaris-InlineStack div.Polaris-InlineStack div div.Polaris-InlineStack button.Polaris-Button.Polaris-Button--pressable.Polaris-Button--variantPrimary.Polaris-Button--sizeMedium.Polaris-Button--textAlignCenter"))
					.click();
			Thread.sleep(4500);

			driver.findElement(By.xpath(
					"//div[@class='Polaris-Labelled--hidden'] //div[@class='Polaris-Connected'] //input[@placeholder='Search or create a customer']"))
					.click();
			driver.findElement(By.xpath(
					"//div[@class='Polaris-Labelled--hidden'] //div[@class='Polaris-Connected'] //input[@placeholder='Search or create a customer']"))
					.sendKeys("James Canada");
			Thread.sleep(1000);

			WebElement input = driver.findElement(By.xpath(
					"//div[contains(@class, 'Polaris-Labelled--hidden')]//div[contains(@class, 'Polaris-Connected')]//input[@placeholder='Search or create a customer']"));

			// Focus the input (optional, if needed)
			input.sendKeys(Keys.ARROW_DOWN);

			// Small wait for the UI to react (optional but helpful)
			Thread.sleep(500);

			// Then press Enter
			input.sendKeys(Keys.ENTER);

			Thread.sleep(5000);

			WebElement checkboxLabel = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//label[.//span[text()='Payment due later']]")));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});",
					checkboxLabel);
			checkboxLabel.click();

			driver.findElement(By.xpath(
					"//button[@class='Polaris-Button Polaris-Button--pressable Polaris-Button--variantPrimary Polaris-Button--sizeMedium Polaris-Button--textAlignCenter'] //span[text()='Create order']"))
					.click();
			Thread.sleep(1000);

			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
					"//div[@class='Polaris-Modal-Dialog__Container']//div[@class='Polaris-Modal-Dialog__Modal']")));

			driver.findElement(By.xpath(
					"  //div[@class='Polaris-Modal-Dialog'] //div //div[3] //div //div //div[@class='Polaris-InlineStack']  //span[text()='Create order']"))
					.click();
			Thread.sleep(5000);
			Orders.click();
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
	         driver.quit(); 
		}
	}

	public static void main(String[] args) {
		createOrders();
	}
}
