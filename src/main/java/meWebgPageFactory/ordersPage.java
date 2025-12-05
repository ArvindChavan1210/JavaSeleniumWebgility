package meWebgPageFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.locators.RelativeLocator;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

import Org.SeleniumJava.abstractClass;

public class ordersPage extends abstractClass {

	private static final Logger logger = LoggerFactory.getLogger(ordersPage.class);
	WebDriver driver;
	Boolean trigger = false;
	private String companyID;
	Boolean isNormalCustomer = false;

	public ordersPage(WebDriver driver) {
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
	@FindBy(xpath = "(//select[@class='Polaris-Select__Input'])[2]")
	WebElement sortBy;
	@FindBy(xpath = "//div[@class='_ResourceItem_1t3oy_1 _VirtualizedResourceItem_1t3oy_29 _ResourceItemWithoutTable_1t3oy_21 _ResourceChild_1t3oy_64'] //div //label //span //span //span[@class='Polaris-Checkbox']")
	WebElement selectOption;
	@FindBy(css = ".Polaris-LegacyCard__Section .Polaris-Box .Polaris-Connected__Item .Polaris-Button")
	WebElement browseButton;
	@FindBy(xpath = "//input[@placeholder='Search products']/following::select[contains(@class,'Polaris-Select__Input')][2]")
	WebElement sortButton;
//	/@FindBy(xpath = "//div[contains(@aria-label, 'Select: apple env')]//div[@class='Polaris-BlockStack']")
//	WebElement items;
	@FindBy(xpath = "//div[@class='Polaris-Modal-Footer'] //div[@class='Polaris-InlineStack'] //span[text()='Add']")
	WebElement addButton;
	@FindBy(xpath = "//div[@class='_FirstColumn_sc8bh_1']")
	WebElement addedProduct;
	@FindBy(xpath = "//div[@class='Polaris-Modal__NoScrollBody'] //div['Polaris-Box'] //li[2]")
	List<WebElement> bannerList;
	@FindBy(xpath="//button[@class='Polaris-Filters__AddFilter']")
	WebElement addFilterButton;

	public void createOrder() {
		logger.info(">>> ENTERED createOrder() method <<<");
		logger.info("Waiting Create Order Button get enabled");
		waitUntillElementVisible(createOrder);
		logger.info("Create Order Button gets enable");
		createOrder.click();
		logger.info("Create Order Button gets Clicked");
		waitUntillElementClickable(browseButton);
	}

	public void addProducts(String productName, String sortByType) {
		try {

			logger.info("Order Page Gets open");
			try {
				assert browseButton.isDisplayed();
			} catch (Exception e) {
				e.getMessage();
				e.printStackTrace();
			}

			browseButton.click();
			logger.info("Browse Button Found! and Clicked");
			logger.info("wait untill modal box is visible");
			waitUntillElementVisible(modalBox);
			Thread.sleep(500);
			logger.info("modal box is visible & waiting for visiblity of sort button");
			waitUntillElementClickable(addFilterButton);
			logger.info("add filter button is visible");
			sortBy.click();
			Thread.sleep(500);
			selectClass(sortBy).selectByVisibleText(sortByType);
			logger.info(sortByType + " Basis Sorting is Done");
			searchProducts.sendKeys(productName);
			logger.info(productName + " searched and is displayed");
			Thread.sleep(2000);
			waitUntillListVisible(bannerList);
			WebElement items = driver.findElement(By.xpath("//div[contains(normalize-space(@aria-label), 'Select: "
					+ productName + "')]//div[@class='Polaris-BlockStack']"));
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

	@FindBy(xpath = "//h3[contains(text(),'Product')]")
	WebElement productAdded;
	@FindBy(xpath = "//div[@class='Polaris-Connected'] //div[@class='Polaris-TextField'] //input[@placeholder='Search or create a customer']")
	WebElement searchCustomer;
	@FindBy(xpath = "//div[@class='Polaris-Popover__ContentContainer']")
	WebElement customersPopup;
	@FindBy(xpath = "//div[@class='Polaris-Popover__ContentContainer'] //div[@class='Polaris-Combobox__Listbox'] //ul //li[@class='Polaris-Listbox-Option'] //div //div //span[@class='_Name_1y6bb_64']")
	List<WebElement> listofCustomer;
	@FindBy(xpath = "//div[@class='Polaris-Combobox__Listbox'] //li[@class='Polaris-Listbox-Option']")
	WebElement B2BCompanyOption;
	@FindBy(xpath = "//a[contains(@href, 'companies')]")
	WebElement getCompanyName;
	@FindBy(xpath = "//button[@aria-label='Edit notes']")
	WebElement EditNotes;
	@FindBy(xpath = "//h3[text()='Customer']")
	WebElement locatorForAddedCustomer;
	@FindBy(xpath = "//li[contains(@data-listbox-option-value, 'CompanyContactRoleAssignment')]")
	List<WebElement> companyOptions;

	public void addCustomer(String customerName) {
		try {

			logger.info(">>> addCustomer() method <<<");
			logger.info("Waiting for Product Added Table to be Visible");
			waitUntillElementVisible(productAdded);
			logger.info("Clicking Search Customer Input");
			waitUntillElementClickable(searchCustomer);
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
			waitUntillElementVisible(locatorForAddedCustomer);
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
				waitUntillElementVisible(B2BCompanyOption);
				Thread.sleep(2000);
			}

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Error while adding customer: " + e.getMessage());
		}
	}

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

	public void for_B2B_addPO_andNotes() {
		try {

			logger.info("B2B Cusomer option provided & the option is visible");
			String identifier = B2BCompanyOption.getDomAttribute("data-listbox-option-value");
			String[] ele = identifier.split("/");
			String req = ele[3];
			companyID = ele[4];
			logger.info("Role :" + req);
			if (req.strip().equalsIgnoreCase("CompanyContactRoleAssignment")) {
				logger.info("Setting trigger to true");
				trigger = true;
				logger.info("Clcking on B2B Company option");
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

		} catch (Exception e) {
			logger.error("Failuer while adding notes and PO for B2B :", e);

		}
	}

	@FindBy(css = ".Polaris-Checkbox__Input")
	WebElement payDueLaterCheckBox;
	@FindBy(css = ".Polaris-Select")
	WebElement paymentTermOptions;
	@FindBy(xpath = "//select[@class='Polaris-Select__Input']//option")
	List<WebElement> paymentTermOptionsList;
	@FindBy(xpath = "//button //span[text()='Create order']")
	WebElement createOrderButton;
	@FindBy(css = ".Polaris-Modal-Dialog__Modal")
	WebElement confirmationPopup;
	@FindBy(xpath = "//div[@class='Polaris-Modal-Dialog__Modal'] //button //span[text()='Create order']")
	WebElement finalCreateButton;
	@FindBy(xpath = "//span[@class='Polaris-Text--root Polaris-Text--bodySm Polaris-Text--semibold']")
	WebElement collectPaymentButton;
	@FindBy(xpath = "//button[@type='button'] //span[normalize-space()='Mark as paid']")
	WebElement markaspaidButton;
	@FindBy(xpath = "//div[@id='PolarisPortalsContainer']//li //div //button //span //span //span")
	List<WebElement> paymentOptions;
	@FindBy(xpath = "(//div[@class='Polaris-Popover__Pane Polaris-Scrollable Polaris-Scrollable--vertical Polaris-Scrollable--horizontal Polaris-Scrollable--scrollbarWidthThin'] //div //div)[1]")
	WebElement paymentOptionsModalBox;
	@FindBy(xpath = "//div[@class='Polaris-Modal-Dialog__Modal'] //div[@class='Polaris-InlineGrid'] //h2")
	WebElement paymentOptionModalBoxHeader;
	@FindBy(xpath = "//div[@class='Polaris-Modal-Section'] //div[@class='Polaris-BlockStack'] //div[@class='Polaris-Select']")
	WebElement methodOptionBox;
	@FindBy(xpath = "//div[@class='Polaris-Modal-Section'] //div[@class='Polaris-BlockStack'] //div[@class='Polaris-Select'] //select")
	List<WebElement> methodOptionsList;

	public void createUnpaidOrder(String term_if_UnpaidOrder) {
		try {

			logger.info("Payment Term Requested :" + term_if_UnpaidOrder);
			logger.info("Clicking on pay due letter checkBox");
			payDueLaterCheckBox.click();
			logger.info("Clicked on pay due letter checkBox & waiting for visiblity of paymentTermOptions");
			waitUntillElementVisible(paymentTermOptions);
			logger.info("paymentTermOptions are visible");
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", paymentTermOptions);
			Thread.sleep(500);
			boolean optionFound = false;
			logger.info("Selecting required option from the list");
			for (WebElement option : paymentTermOptionsList) {
				if (option.getText().equalsIgnoreCase(term_if_UnpaidOrder)) {
					option.click();
					optionFound = true;
					break; //
				}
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
			logger.info(
					"Final create button clicked, order create without payment functionality competed by creating the order");

			Thread.sleep(2000);

			if (!optionFound) {
				logger.warn("Payment Term '" + term_if_UnpaidOrder + "' not found in options.");
			}

		} catch (Exception e) {
			logger.error("Failed while creating unpaid order", e.getCause());
		}

	}

	@FindBy(css = ".Polaris-Modal-Dialog__Modal")
	WebElement paymentModalBox;
	@FindBy(xpath = "(//div[@class='Polaris-Select']//select[@class='Polaris-Select__Input'])[2]/option")
	List<WebElement> options;
	@FindBy(xpath = "//div[@class='Polaris-Modal-Section'] //div[@class='Polaris-Select']")
	WebElement methodListDropDown;
	@FindBy(xpath = " //span[text()='Create order']")
	WebElement orderCreateButton;
	@FindBy(xpath = "//div[@class='Polaris-Popover__ContentContainer']")
	WebElement paymentOptionsPopOver;
	@FindBy(xpath = "//span[@class='Polaris-ActionList__Text']")
	List<WebElement> popoveroptions;

	public void createPaidOrder(String paymentMode, String paymentOption) {
		try {
			Thread.sleep(2000);
			logger.info("Waiting for Collect Payment Button");
			waitUntillElementClickable(collectPaymentButton);
			Thread.sleep(500);
			logger.info("Collect Payment Button is Visible");
			System.out.println(collectPaymentButton.getText());
			Thread.sleep(500);
			if (collectPaymentButton.getText().equalsIgnoreCase(paymentMode)) {
				collectPaymentButton.click();
				logger.info("Clicked on Collect Payment Button");
				Thread.sleep(500);
				waitUntillElementVisible(paymentModalBox);
				logger.info("payment options modal box is visible now collecting the list options");
				waitUntillElementClickable(methodListDropDown);
				methodListDropDown.click();
				Thread.sleep(500);
				for (WebElement webElement : options) {
					if (webElement.getText().equalsIgnoreCase(paymentOption)) {
						webElement.click();
						break;
					}
				}
				logger.info("Selected payment option now clicking on create order button");
				waitUntillElementClickable(orderCreateButton);
				orderCreateButton.click();
				logger.info("Order create button clicked");

			} else {
				collectPaymentButton.click();
				logger.info("Clicked on Collect Payment Button");
				waitUntillElementVisible(paymentOptionsPopOver);
				Thread.sleep(200);
				for (WebElement element : popoveroptions) {
					if (element.getText().equalsIgnoreCase(paymentMode)) {
						element.click();
						break;
					}
				}
				waitUntillElementVisible(paymentModalBox);
				logger.info("payment options modal box is visible now collecting the list options");
				Thread.sleep(200);
				methodListDropDown.click();
				Thread.sleep(500);
				for (WebElement webElement : options) {
					System.out.println(webElement.getText());
					if (webElement.getText().equalsIgnoreCase(paymentOption)) {
						webElement.click();
						break;
					}
				}
				logger.info("Selected payment option now clicking on create order button");
				waitUntillElementClickable(orderCreateButton);
				orderCreateButton.click();
				logger.info("Order create button clicked");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@FindBy(xpath = "//div[@class='Polaris-Frame-Toast']")
	WebElement toastMessage;
	@FindBy(xpath = "//button[@class='Polaris-Button Polaris-Button--pressable Polaris-Button--variantPrimary Polaris-Button--sizeMedium Polaris-Button--textAlignCenter'] //span[text()='Done']")
	WebElement productAdddoneButton;

	public void addSecondProduct(String secondProductName, String sortByType) {
		try {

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
			searchProducts.sendKeys(secondProductName);
			logger.info(secondProductName + " searched and is displayed");
			Thread.sleep(1500);
			WebElement items = driver.findElement(By.xpath("//div[contains(normalize-space(@aria-label), 'Select: "
					+ secondProductName + "')]//div[@class='Polaris-BlockStack']"));
			waitUntillElementClickable(items);
			items.click();
			waitUntillElementClickable(productAdddoneButton);
			productAdddoneButton.click();
			logger.info("Add Button Clicked");

//			logger.info("Is Send Invoice to customer checkbox is visible");
//			waitUntillElementVisible(checkBox);
//			logger.info("Is Send Invoice to customer checkbox is selected");
//			assert checkBox.isSelected();
//			logger.info("Is Send Invoice to customer checkbox is Selected"+checkBox.isSelected());
//			checkBox.click();

			logger.info("waiting untill update order button gets clickable");
			waitUntillElementClickable(updateOrderButton);
			updateOrderButton.click();
			waitUntillElementVisible(toastMessage);
			logger.info("-----" + toastMessage.getText() + "-----");
			waitUntillElementDissapear(toastMessage);

		} catch (Exception e) {
			logger.error("Error while adding second product", e);
		}

	}

	@FindBy(xpath = "(//a[@id='Edit'] //span[text()='Edit'])[1]")
	WebElement editButton;
	@FindBy(xpath = "//button[@class='Polaris-Button Polaris-Button--pressable Polaris-Button--variantSecondary Polaris-Button--sizeMedium Polaris-Button--textAlignCenter Polaris-Button--iconWithText'] //span[text()='Add product']")
	WebElement AddProductButton;
	@FindBy(xpath = "//button[@class='Polaris-Button Polaris-Button--pressable Polaris-Button--variantPrimary Polaris-Button--sizeMedium Polaris-Button--textAlignCenter Polaris-Button--fullWidth'] //span[text()='Update order']")
	WebElement updateOrderButton;

	public void clickEditOrder() {
		try {

			waitUntillElementClickable(editButton);
			logger.info("Clicking on Edit order button");
			editButton.click();
			logger.info("Edit order button clicked");
			logger.info("Waiting for Add product button become clickable");
			waitUntillElementClickable(AddProductButton);
			logger.info("Add product button become clickable");
			AddProductButton.click();
			logger.info("Clicked on Add product button");

		} catch (Exception e) {
			logger.error("Error while updating the order", e);
		}

	}

	@FindBy(xpath = "//div[@class='Polaris-InlineStack'] //a //span[text()='Fulfill item']")
	WebElement fullfillmentButton;
	@FindBy(xpath = "//div[@class='Polaris-TextField'] //input[@class='Polaris-TextField__Input']")
	WebElement inputFiled;
	@FindBy(xpath = "//div[@class='Polaris-TextField Polaris-TextField--centeredSuffix']")
	WebElement shippingCarrierFieldBox;
	@FindBy(css = ".Polaris-Combobox__Listbox")
	WebElement combobox;
	@FindBy(xpath = "//div[@class='Polaris-Combobox__Listbox'] //ul //li //div //div //div")
	List<WebElement> carrierList;
	@FindBy(xpath = "//button[@class='Polaris-Button Polaris-Button--pressable Polaris-Button--variantPrimary Polaris-Button--sizeMedium Polaris-Button--textAlignCenter Polaris-Button--fullWidth'] //span[text()='Fulfill item']")
	WebElement fullfillItemButton;

	public void fulfillment() {
		try {
			logger.info("Wait Untill fullfillment Button visible");
			waitUntillElementClickable(fullfillmentButton);
			assert fullfillmentButton.isDisplayed();
			logger.info("fullfillment Button is visible");
			fullfillmentButton.click();
			logger.info("fullfillment Button clicked");
			assert inputFiled.isEnabled();
			waitUntillElementVisible(inputFiled);
			Random rand = new Random();
			int num = rand.nextInt(10000000, 100000000);
			String value = "TrackingID : " + String.valueOf(num);
			logger.info(value + " is entered in fullfillment Tracking ID Field");
			inputFiled.sendKeys(value);
			logger.info("Clicking on carrier selector field");
			shippingCarrierFieldBox.click();
			logger.info("carrier selector field clicked");
			waitUntillElementVisible(combobox);
			logger.info("Selecting required carrier from the list");
			for (WebElement webElement : carrierList) {
				if (webElement.getText().toLowerCase().equals("usps")) {
					webElement.click();
				}
				break;
			}
			logger.info("required carrier selected from list");
			assert fullfillItemButton.isEnabled();
			logger.info("Clicking on fullfill Item Button");
			fullfillItemButton.click();
			logger.info("fullfill Item Button Clicked");
			logger.info("Wait Unitill toastMessage dispay");
			waitUntillElementDissapear(toastMessage);
			logger.info("toastMessage disappear");
			Thread.sleep(2000);
		} catch (Exception e) {
			logger.error("Error while creating fullfilment ", e);
		}

	}

	public void gotoDashBoard() {
		dashboardPage dashboardPage = new dashboardPage(driver);
		dashboardPage.navElements("Orders");
	}

	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/main[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[3]/div[1]/table[1]/tbody[1]/tr[1]/td[2]/div[1]/div[1]/div[2]/div[1]/div[1]/input[1]")
	WebElement productQty;

	public void productquantity() {
		try {
			Random rand = new Random();
			int num = rand.nextInt(1, 5);
			logger.info("Product Quantity :" + num);
			logger.info("Waiting for product quantity field to get enabled");
			waitUntillElementVisible(productQty);
			logger.info("product quantity field is enabled");
			logger.info("Clearing product quantity field");
			productQty.click();
			productQty.sendKeys(Keys.BACK_SPACE);
			logger.info("Cleared product quantity field");
			logger.info("Sending Product Quantity :" + num);
			productQty.sendKeys(String.valueOf(num));
		} catch (Exception e) {
			logger.error("Error while adding product quantity ", e);
		}
	}

	@FindBy(css = ".Polaris-Choice__Control")
	WebElement checkBox;

	public void uncheckSendInvoice() {
		try {

		} catch (Exception e) {
			logger.error("Error while unchecking the send invoice checkbox");
		}
	}

	@FindBy(xpath = "//span[contains(normalize-space(), 'Add discount')]")
	WebElement addDiscountLink;
	@FindBy(xpath = "//h2[contains(normalize-space(),'Add discount')]")
	WebElement addDiscountPopup;
	@FindBy(xpath = "//h6[contains(normalize-space(),'Add custom order discount')]")
	WebElement customDiscountOption;
	@FindBy(xpath = "//div[@id='manual-discount-toggle'] //input[@id='discountFixedAmount']")
	WebElement discountByAmount;
	@FindBy(xpath = "//div[@id='manual-discount-toggle'] //div[@class='Polaris-Select'] //select")
	WebElement selectByPercentage;
	@FindBy(xpath = "//div[@id='discountPercentage-Suffix']")
	WebElement discountSuffix;
	@FindBy(xpath = "//input[@id='discountPercentage']")
	WebElement discountInput;
	@FindBy(xpath = "//span[normalize-space()='Done']")
	WebElement donebutton;
	@FindBy(xpath = "//span[normalize-space()='Edit discount']")
	WebElement editDiscountButton;

	public void addDiscount(String discountType, String value) {
		try {
			logger.info("---addDiscount() method is called---");
			logger.info("Wait untill addDiscount linke become clickable");
			WebElement addDiscount = driver
					.findElement(By.xpath("//span[contains(normalize-space(), 'Add discount')]"));
			waitUntillElementClickable(addDiscount);
			safeClick(By.xpath("//span[contains(normalize-space(), 'Add discount')]"));
			logger.info("addDiscount linke became clickable, hence clicking");
			addDiscount.click();
			logger.info("wait unitll modal box visible");
			waitUntillElementVisible(NotesModalBox);
			assert NotesModalBox.isDisplayed();
			logger.info("is modal box option visible :" + NotesModalBox.isDisplayed());
			logger.info("Waiting for addDiscountPopup visibility");
			waitUntillElementVisible(addDiscountPopup);
			logger.info("addDiscount popup is visible");
			logger.info("clicking on customDiscountOption");
			customDiscountOption.click();
			logger.info("customDiscountOption is clicked");
			logger.info("Waiting for discountByAmount option visiblity");
			waitUntillElementVisible(discountByAmount);
			logger.info("discountByAmount option is visible");
			logger.info(discountType + ": Option request");
			if (discountType.toLowerCase().equals("amount")) {
				logger.info(discountType + ": Value sent");
				discountByAmount.sendKeys(value);
			} else if (discountType.toLowerCase().equals("percentage")) {
				logger.info("% Type discount option selction from dropdown started");
				boolean matched = false;
				List<WebElement> options = selectClass(selectByPercentage).getOptions();
				for (WebElement webElement : options) {
					String optionText = webElement.getText().trim();
					System.out.println(optionText);
					logger.info(webElement.getText() + ": Option found");
					if (optionText.toLowerCase().equalsIgnoreCase(discountType.toLowerCase())) {
						selectClass(selectByPercentage).selectByVisibleText(optionText);
						logger.info("Selected " + webElement.getText());
						matched = true;
						break;
					}
				}

				if (!matched) {
					throw new NoSuchElementException("Option '" + discountType + "' not found in dropdown.");

				}
				logger.info("Waiting for getting discountSuffix enable");
				waitUntillElementVisible(discountSuffix);
				logger.info("discountSuffix enable sending value =" + value);
				discountInput.sendKeys(value);
			}
			logger.info("Waiting for done button");
			waitUntillElementVisible(donebutton);
			logger.info("Done Button enabled, clicking on it");
			donebutton.click();
			logger.info("Clicked on Done Button, waiting for page load and visiblity of editDiscountButton");
			waitUntillElementVisible(editDiscountButton);
			logger.info("editDiscountButton visible, discount addition process complete");

		} catch (Exception e) {
			logger.error("Failed while creating discount", e);
		}
	}

	@FindBy(xpath = "//span[contains(text(), 'shipping or delivery')]")
	WebElement addShippingLink;
	@FindBy(xpath = "//h2[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'shipping')]")
	WebElement shippingModal;
	@FindBy(xpath = "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'custom shipping')]")
	WebElement customShippingOption;
	@FindBy(xpath = "//input[@placeholder='Free shipping']")
	WebElement addShippingMethod;
	@FindBy(xpath = "//span[normalize-space(.) = 'Price']")
	WebElement priceLocation;
	@FindBy(xpath = "//span[@class='Polaris-Banner__BannerIcon Polaris-Banner__text--warning']")
	WebElement warning;
	@FindBy(xpath = "//span[text()='Edit shipping or delivery']")
	WebElement editShipping;

	public void addShipping() {
		try {
			logger.info("---Shipping Charges Addition process started---");
			logger.info("Waiting untill Add shipping link visible");
			Thread.sleep(1000);
			WebElement shippingLink = driver.findElement(By.xpath("//span[contains(text(), 'shipping or delivery')]"));
			waitUntillElementClickable(shippingLink);
			logger.info("Add shipping link is visible");
			safeClick(By.xpath("//span[contains(text(), 'shipping or delivery')]"));
			logger.info("Waiting for shipping detail addition modal box visiblity");
			waitUntillElementVisible(shippingModal);
			Thread.sleep(1000);
			logger.info("Modal Box is visible");
			logger.info("Selecting custom shipping option");
			if (driver
					.findElements(By.xpath("//span[@class='Polaris-Banner__BannerIcon Polaris-Banner__text--warning']"))
					.isEmpty()) {
				customShippingOption.click();
				logger.info("Custom shipping option is selected");
				logger.info("Adding Shipping Method ChargesInformation");
				addShippingMethod.sendKeys("USPS Shipping Charges");}
//			} else if (driver.findElement(By.xpath("//span[text()='Shipping rates']")).isDisplayed()) {
//				customShippingOption.click();
//				logger.info("Custom shipping option is selected");
//				logger.info("Adding Shipping Method ChargesInformation");
//				addShippingMethod.sendKeys("USPS Shipping Charges");
//			}

			else {
				logger.info("Adding Shipping Method ChargesInformation");
				addShippingMethod.sendKeys("USPS Shipping Charges");
			}

			logger.info("Shipping charges information added, now adding the amount");
			Random random = new Random();
			double shippingPrice = random.nextDouble(0.00, 10.00);
			BigDecimal rounded = new BigDecimal(shippingPrice).setScale(2, RoundingMode.HALF_UP);
			logger.info("Adding amount :" + shippingPrice);
//			driver.findElement(RelativeLocator.with(By.xpath("//input[@class='Polaris-TextField__Input']"))
//					.below(By.xpath("//span[normalize-space(.) = 'Price']"))).sendKeys(String.valueOf(rounded));
			driver.findElement(By.xpath("//input[@placeholder='0.00']")).sendKeys(String.valueOf(rounded));
			logger.info("Waiting for done button");
			waitUntillElementVisible(donebutton);
			logger.info("Done Button enabled, clicking on it");
			donebutton.click();
			logger.info("Clicked on Done Button, waiting for page load and visiblity of editShippingButton");
			waitUntillElementVisible(editShipping);
			logger.info("editShippingButton visible, Shipping addition process complete");
			Thread.sleep(500);
		} catch (Exception e) {
			logger.info("Failed while creating shipping", e);
		}
	}

	public void safeClick(By locator) {
		int attempts = 0;
		while (attempts < 2) {
			try {
				WebElement el = driver.findElement(locator);
				waitUntillElementClickable(el);
				el.click();
				break;
			} catch (StaleElementReferenceException e) {
				attempts++;
				logger.warn("Stale element, retrying: " + locator);
			}
		}
	}

	@FindBy(xpath = "//div[@class='Polaris-Label']//span[contains(text(),'Currency')]")
	WebElement currencySymbol;
	@FindBy(xpath = "//div[@class='Polaris-Select'] //optgroup //option")
	WebElement selectCurrency;

	public void orderCurrency() {
		try {
			Thread.sleep(200);
			assert currencySymbol.isDisplayed();
			WebElement currencyDropdown = driver.findElement(with(By.tagName("div")).below(currencySymbol));
			currencyDropdown.click();
			Thread.sleep(200);
			waitUntillElementVisible(selectCurrency);
			selectClass(selectCurrency).selectByVisibleText("US Dollar");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void getFlagCount() {
		try {
			Thread.sleep(1500);
			List<WebElement> flags = driver.findElements(By.xpath(
					"//span[@class='Polaris-Badge']//span[@class='Polaris-Text--root Polaris-Text--bodySm Polaris-Text--medium']"));
			int j = 0;
			for (int i = 0; i < flags.size(); i++) {
				System.out.println(flags.get(i).getText());
				if (flags.get(i).getText().equalsIgnoreCase("Paid")) {
					j++;
				}
			}
			System.out.println("Count of paid Flags :" + j);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
