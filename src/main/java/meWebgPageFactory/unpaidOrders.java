package meWebgPageFactory;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Org.SeleniumJava.abstractClass;

public class unpaidOrders extends abstractClass {

	WebDriver driver;
	private static final Logger logger = LoggerFactory.getLogger(ordersPage.class);
	Boolean trigger = false;
	private String companyID;
	dashboardPage dashboardPage;

	public unpaidOrders(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@class='Polaris-Button Polaris-Button--pressable Polaris-Button--variantPrimary Polaris-Button--sizeMedium Polaris-Button--textAlignCenter'] //span[text()='Create order']")
	WebElement createOrder;
	@FindBy(id = "#productPicker")
	WebElement searchProduct;
	@FindBy(css = ".Polaris-Modal__NoScrollBody")
	WebElement modalBox;
	@FindBy(css = ".Polaris-Filters__SearchField .Polaris-TextField__Input")
	WebElement searchProducts;
	@FindBy(xpath = "//div[@class='_FiltersStack_tg65d_1'] //div[@class='Polaris-Select'] //select")
	WebElement sortBy;
	@FindBy(xpath = "//div[@class='_ResourceItem_1t3oy_1 _VirtualizedResourceItem_1t3oy_29 _ResourceItemWithoutTable_1t3oy_21 _ResourceChild_1t3oy_64'] //div //label //span //span //span[@class='Polaris-Checkbox']")
	WebElement selectOption;
	@FindBy(css = ".Polaris-LegacyCard__Section .Polaris-Box .Polaris-Connected__Item .Polaris-Button")
	WebElement browseButton;
	@FindBy(xpath = "//div[@class='_FiltersStack_tg65d_1'] //div[@class='Polaris-Select']")
	WebElement sortButton;
	// @FindBy(xpath = "//div[contains(@class, 'ResourceItem') and contains(@class, 'VirtualizedResourceItem') and contains(@class, 'ResourceItemWithoutTable')]")
	// WebElement items;
	@FindBy(xpath = "//div[@class='Polaris-Modal-Footer'] //div[@class='Polaris-InlineStack'] //span[text()='Add']")
	WebElement addButton;
	@FindBy(xpath = "//div[@class='_FirstColumn_sc8bh_1']")
	WebElement addedProduct;
	@FindBy(xpath="//span[text()='Product']")
	WebElement productLocatoronSearchProductModalBox;

	public void createOrder() {
		logger.info(">>>For Unpaid Orders ENTERED createOrder() method <<<");
		logger.info("Waiting Create Order Button get enabled");
		waitUntillElementVisible(createOrder);
		logger.info("Create Order Button gets enable");
		createOrder.click();
		logger.info("Create Order Button gets Clicked");
	}

	public void addProducts(String productName, String sortByType) {
		try {

			logger.info("Order Page Gets open");
			waitUntillElementClickable(browseButton);
			assert browseButton.isDisplayed();
			browseButton.click();
			logger.info("Browse Button Found! and Clicked");
			logger.info("wait untill modal box is visible");
			waitUntillElementVisible(modalBox);
			Thread.sleep(500);
			logger.info("modal box is visible & waiting for visiblity of sort button");
			waitUntillElementClickable(sortButton);
			logger.info("sort button is visible");
			sortButton.click();
			logger.info("Sort By Button Clicked");
			logger.info(sortByType + " : Found");
			selectClass(sortBy).selectByVisibleText(sortByType);
			logger.info(sortByType + " Basis Sorting is Done");
			searchProducts.sendKeys(productName);
			waitUntillElementVisible(productLocatoronSearchProductModalBox);
			logger.info(productName + " searched and is displayed");
			Thread.sleep(1000);
			// Dynamically create locator
			WebElement items=driver.findElement(By.xpath("//div[contains(@aria-label, 'Select: "+productName+"')]//div[@class='Polaris-BlockStack']"));
			waitUntillElementClickable(items);
			items.click();
			waitUntillElementClickable(addButton);
			addButton.click();
			logger.info("Add Button Clicked");
			waitUntillElementVisible(addedProduct);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// div[@class='Polaris-Combobox__Listbox'] //ul[@class='Polaris-Listbox']
	@FindBy(xpath = "//h3[text()='Product']")
	WebElement productAdded;
	@FindBy(xpath = "//div[@class='Polaris-Connected'] //div[@class='Polaris-TextField'] //input[@placeholder='Search or create a customer']")
	WebElement searchCustomer;
	@FindBy(xpath = "//div[@class='Polaris-Popover__ContentContainer']")
	WebElement customersPopup;
	@FindBy(xpath = "//li[@class='Polaris-Listbox-Option'] //div //div //span[@class='_Name_1y6bb_64']")
	List<WebElement> listofCustomer;
	@FindBy(xpath = "//li[contains(@data-listbox-option-value, 'CompanyContactRoleAssignment')]")
	List<WebElement> companyOptions;
	@FindBy(xpath = "//a[contains(@href, 'companies')]")
	WebElement getCompanyName;
	@FindBy(xpath = "//button[@aria-label='Edit notes']")
	WebElement EditNotes;
	@FindBy(xpath = "//div[@class='Polaris-Modal-Section']")
	WebElement NotesModalBox;
	@FindBy(xpath = "//div[@class='Polaris-Modal-Section'] //textarea")
	WebElement enterText;
	@FindBy(xpath = "//span[text()='Done']")
	WebElement doneButton;
	@FindBy(xpath = "//button[@aria-label='Edit PO number']")
	WebElement editPONumber;
	@FindBy(xpath = "//div[@class='Polaris-TextField'] //input")
	WebElement textInput;
	@FindBy(css = ".Polaris-Checkbox__Input")
	WebElement payDueLaterCheckBox;
	@FindBy(xpath = "//div[@class='Polaris-Bleed']//div[@class='Polaris-Select']//select")
	WebElement paymentTermOptions;
	@FindBy(xpath = "//div[@class='Polaris-Bleed'] //div[@class='Polaris-Select'] //select //option")
	List<WebElement> paymentTermOptionsList;
	@FindBy(xpath = "//button[span[contains(text(),'Create order')]]")
	WebElement createOrderButton;
	@FindBy(css = ".Polaris-Modal-Dialog__Modal")
	WebElement confirmationPopup;
	@FindBy(xpath = "//div[@class='Polaris-Modal-Dialog__Modal'] //button //span[text()='Create order']")
	WebElement finalCreateButton;
	@FindBy(xpath = "//span[@class='Polaris-Text--root Polaris-Text--bodySm Polaris-Text--semibold Polaris-Text--breadcrumbsExperimental']")
	WebElement collectPaymentButton;
	@FindBy(xpath = "//div[@class='Polaris-Box'] //ul //li //button //span")
	List<WebElement> paymentOptions;
	@FindBy(xpath = "(//div[@class='Polaris-Popover__Pane Polaris-Scrollable Polaris-Scrollable--vertical Polaris-Scrollable--horizontal Polaris-Scrollable--scrollbarWidthThin'] //div //div)[1]")
	WebElement paymentOptionsModalBox;
	@FindBy(xpath = "//div[@class='Polaris-Modal-Dialog__Modal'] //div[@class='Polaris-InlineGrid'] //h2")
	WebElement paymentOptionModalBoxHeader;
	@FindBy(xpath = "//div[@class='Polaris-Modal-Section'] //div[@class='Polaris-BlockStack'] //div[@class='Polaris-Select']")
	WebElement methodOptionBox;
	@FindBy(xpath = "//div[@class='Polaris-Modal-Section'] //div[@class='Polaris-BlockStack'] //div[@class='Polaris-Select'] //select")
	List<WebElement> methodOptionsList;
	@FindBy(xpath = "//div[@class='Polaris-Frame-Toast'] //div //span")
	WebElement toastMessage;
	@FindBy(xpath = "//a[contains(@href, '/store/mewebg/customers/')]")
	WebElement customerVisibility;
	@FindBy(xpath = "//span[normalize-space(text())='Payment terms']")
	WebElement paymentTermLocator;

	public void unpaidOrderWithTerms(String customerName, String term_if_UnpaidOrder) {
		try {

			logger.info(">>> addCustomer() method <<<");
			logger.info("Waiting for Product Added Table to be Visible");
			waitUntillElementVisible(productAdded);
			logger.info("Clicking Search Customer Input");
			waitUntillElementClickable(searchCustomer);
			assert searchCustomer.isDisplayed();
			searchCustomer.sendKeys(customerName);
			logger.info("Customer Name Entered: " + customerName);
			logger.info("Waiting for Customer Popup to Appear");
			Thread.sleep(2000);
			waitUntillElementVisible(customersPopup);
			logger.info("Customer popup is displayed? " + customersPopup.isDisplayed());
			for (WebElement webElement : listofCustomer) {
				String elementText = webElement.getText().trim();
				logger.info("Customer in List: " + elementText);

				if (elementText.equalsIgnoreCase(customerName.trim())) {
					logger.info("Customer Selected: " + elementText);
					webElement.click();
					break;
				}
			}

			Thread.sleep(2000);

			if (!companyOptions.isEmpty() && companyOptions.get(0).isDisplayed()) {
				WebElement B2BCompanyOption = companyOptions.get(0);
				logger.info("B2B Customer option provided & the option is visible");

				String identifier = B2BCompanyOption.getDomAttribute("data-listbox-option-value");
				String[] ele = identifier.split("/");
				String req = ele[3];
				companyID = ele[4];

				logger.info("Role :" + req);
				if (req.strip().equalsIgnoreCase("CompanyContactRoleAssignment")) {
					logger.info("Setting trigger to true");
					trigger = true;
					logger.info("Clicking on B2B Company option");
					B2BCompanyOption.click();
				}

				if (trigger == true) {
					logger.info("Trigger is true hence waiting for getting company name visible");
					waitUntillElementVisible(getCompanyName);
					logger.info("Comapany Name :" + getCompanyName.getText().strip());
				}
				logger.info("Click on Edit Notes icon");
				EditNotes.click();
				logger.info("Wait Until Notes Modal box is visible");
				waitUntillElementVisible(NotesModalBox);
				logger.info("Notes Modal Box is visible" + NotesModalBox.isDisplayed());
				enterText.sendKeys("CompanyName :" + getCompanyName.getText() + ", Company ID:" + companyID);
				logger.info("Company Name and Company ID Entered, clicking on done button");
				waitUntillElementClickable(doneButton);
				doneButton.click();
				logger.info("Done Button Clicked");
				Thread.sleep(300);
				logger.info("Clciking on Edit PO Button");
				editPONumber.click();
				logger.info("Edit PO Button clicked");
				waitUntillElementClickable(NotesModalBox);
				logger.info("Entering PO Number");
				Random rand = new Random();
				int num = rand.nextInt(10000000, 100000000);
				String PONumber = "PO#-" + String.valueOf(num);

				driver.findElement(RelativeLocator.with(By.xpath("//div[@class='Polaris-TextField'] //input"))
						.below(By.xpath("//span[contains(text(), 'PO number')]"))).sendKeys(PONumber);
				logger.info("PO Number:" + PONumber + " Entered");
				logger.info("Clicking on done Button");
				doneButton.click();
				logger.info("Done Button Clicked & Setting trigger to false");
				trigger = false;
				logger.info("trigger set to false");
				selectTerm(term_if_UnpaidOrder);
			} else {
				
				selectTerm(term_if_UnpaidOrder);
			}

		} catch (Exception e) {
			logger.error("Failed While creating unpaid order with terms", e);
		}

	}

	public void selectTerm(String term_if_UnpaidOrder) {
		try {
			waitUntillElementVisible(customerVisibility);
			logger.info("Customer Visible :" + customerVisibility.getText());
			Thread.sleep(1500);
			logger.info("Order Currency Change in Place");
		
			Thread.sleep(1500);
			logger.info("Order currency changed to USD");
			logger.info("Payment Term Requested :" + term_if_UnpaidOrder);
			logger.info("Clicking on pay due letter checkBox");
			payDueLaterCheckBox.click();
			logger.info("Clicked on pay due letter checkBox & waiting for visiblity of paymentTermOptions");
			waitUntillElementVisible(paymentTermLocator);
			logger.info("paymentTermOptions are visible");
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", paymentTermOptions);
			Thread.sleep(500);
			boolean optionFound = false;
			logger.info("Selecting required option from the list");
			for (WebElement option : paymentTermOptionsList) {
				logger.info("Available Option: " + option.getText());
				if (option.getText().trim().equalsIgnoreCase(term_if_UnpaidOrder.trim())) {
					logger.info("Payment Term selected: " + option.getText());
					optionFound = true;
					option.click();
					break;
				}
			}

			if (!optionFound) {
				logger.warn("Payment Term '" + term_if_UnpaidOrder + "' not found in the dropdown options.");
				throw new NoSuchElementException("No matching payment term: " + term_if_UnpaidOrder);
			}

			logger.info("Required option selected, now waiting for create order button clickable");
			waitUntillElementClickable(createOrderButton);
			logger.info("Clicking on create order button");
			createOrderButton.click();
			logger.info("create order button clicked waiting for confirmation popup");
			waitUntillElementVisible(confirmationPopup);
			logger.info("confirmation popup visible wating for final create button clickable");
			waitUntillElementClickable(finalCreateButton);
			logger.info("clicking on final create button");
			finalCreateButton.click();
			waitUntillElementVisible(toastMessage);
			logger.info("---" + toastMessage.getText() + "---");
			dashboardPage = new dashboardPage(driver);
			dashboardPage.navElements("Orders");

		} catch (Exception e) {
			logger.error("Error while adding payment terms", e);
		}
	}

	@FindBy(xpath = "//div[@class='Polaris-Label']//span[contains(text(),'Currency')]")
	WebElement currencySymbol;
	@FindBy(xpath = "//div[@class='Polaris-Select'] //optgroup //option")
	List<WebElement> options;
	@FindBy(xpath = "//select[contains(@class,'Polaris-Select__Input')]")
	WebElement currencyDropdown;

	
}
