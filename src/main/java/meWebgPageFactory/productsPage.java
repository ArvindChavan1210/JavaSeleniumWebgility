package meWebgPageFactory;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Org.SeleniumJava.abstractClass;
import Org.SeleniumJava.writeExcelData;

public class productsPage extends abstractClass {
	WebDriver driver;

	public productsPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// @FindBy(xpath = "(//input[@class='Polaris-Checkbox__Input'])[1]")
	// WebElement locator;
	@FindBy(xpath = "//div[@class='Polaris-Table-TableCell'] //a[contains(@href,'/products')]")
	List<WebElement> products;

	public List<String> prod_list(String sheetName) {
		try {
			System.out.println("Sheet Name :" + sheetName);
			waitUntillListVisible(products);
			List<String> productsList = products.stream().map(e -> e.getText().strip()).collect(Collectors.toList());
			List<String> picked = new ArrayList<>();
//			Random rand = new Random();
			for (int i = 0; i < 5; i++) {
				if (productsList.get(i).equalsIgnoreCase("Gift Card")) {
					continue;
				}
				picked.add(productsList.get(i).strip());
			}
			Thread.sleep(1500);
			System.out.println(productsList);
			writeExcelData.writeToFile("productName", sheetName, "testData", picked);
			return picked;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@FindBy(xpath = "//div[@class='Polaris-Table-TableHeadingRow'] //div[@role='columnheader']")
	List<WebElement> columnHeaders;
	HashMap<String, Integer> productQty = new HashMap<>();
	List<String> shortageProducts = new ArrayList<String>();

	public void getProducts(String sheetName) {
		try {
			Thread.sleep(2000);
			waitUntillListVisible(products);
			int colIndex = -1;
			for (int i = 0; i < columnHeaders.size(); i++) {
				String headerText = columnHeaders.get(i).getText().trim();
				if (!headerText.isEmpty()) {
					if (headerText.equalsIgnoreCase("Inventory")) {
						colIndex = i + 1;
						break;
					}
				}
			}

			List<WebElement> inventoryQuantityList = driver
					.findElements(By.xpath("//div[@aria-colindex=" + colIndex + "]"));
			List<String> productNames = new ArrayList<>();
			List<String> productQuantity = new ArrayList<>();

			if (products.size() == inventoryQuantityList.size()) {
				for (WebElement element : products) {
					productNames.add(element.getText().strip());
				}

				for (WebElement qty : inventoryQuantityList) {
					String rawQty = qty.getText().strip().split(" ", 2)[0].strip();
					try {
						productQuantity.add(rawQty);
					} catch (Exception e) {
						productQuantity.add("0");
					}
				}

				if (productNames.size() == productQuantity.size()) {
					for (int i = 0; i < productNames.size(); i++) {
						int qtyValue = 0;
						try {
							qtyValue = Integer.parseInt(productQuantity.get(i));
						} catch (NumberFormatException e) {
							// fallback to 0
						}
						productQty.put(productNames.get(i), qtyValue);
					}
				}
			}

			for (String product : productQty.keySet()) {
				int qty = productQty.get(product);
				if (qty < 100) {
//					System.out.println("Low stock: " + product + " => " + qty);
					shortageProducts.add(product);
				}
			}

//			System.out.println(shortageProducts);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	@FindBy(xpath = "//button[@aria-label='Search and filter products']")
	WebElement searchFilterButton;
	@FindBy(xpath = "//input[@placeholder='Searching all products']")
	WebElement searchProductBox;
	@FindBy(xpath = "//div[@class='Polaris-Table-TableCell__TableCellContent'] //a //span")
	List<WebElement> matchingProducts;
	@FindBy(xpath = "//span[text()='Title']")
	WebElement titleLocator;
	@FindBy(xpath = "//span[text()='Available']")
	WebElement availabaleField;
	@FindBy(xpath = "//button //span[text()='Cancel']")
	WebElement cancelButton;

	public void updateProduct() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(searchFilterButton));
			searchFilterButton.click();
			wait.until(ExpectedConditions.visibilityOf(searchProductBox));
			for (int i = 0; i < shortageProducts.size(); i++) {
				searchProductBox.sendKeys(shortageProducts.get(i));
				wait.until(ExpectedConditions.elementToBeClickable(cancelButton));
				wait.until(ExpectedConditions.visibilityOfAllElements(matchingProducts));
				for (WebElement element : matchingProducts) {
					System.out.println(element.getText());
					if (element.getText().strip().equalsIgnoreCase(shortageProducts.get(i))) {
						element.click();
						break;
					}
				}
				wait.until(ExpectedConditions.visibilityOf(titleLocator));
				assert titleLocator.isDisplayed();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
